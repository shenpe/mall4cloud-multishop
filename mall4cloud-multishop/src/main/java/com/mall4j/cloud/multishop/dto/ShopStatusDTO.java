package com.mall4j.cloud.multishop.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * 平台端店铺营业状态治理参数
 *
 * @author mall4cloud
 */
@Schema(description = "平台端店铺营业状态治理参数")
public class ShopStatusDTO {

    @NotNull(message = "店铺id不能为空")
    @Schema(description = "店铺id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long shopId;

    @NotNull(message = "店铺营业状态不能为空")
    @Schema(description = "店铺营业状态：0 停业中，1 营业中", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer shopStatus;

    public Long getShopId() {
        return shopId;
    }

    public void setShopId(Long shopId) {
        this.shopId = shopId;
    }

    public Integer getShopStatus() {
        return shopStatus;
    }

    public void setShopStatus(Integer shopStatus) {
        this.shopStatus = shopStatus;
    }

    @Override
    public String toString() {
        return "ShopStatusDTO{" +
                "shopId=" + shopId +
                ", shopStatus=" + shopStatus +
                '}';
    }
}
