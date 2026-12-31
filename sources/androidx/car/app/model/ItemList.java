package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<fx5> mItems;
    private final CarText mNoItemsMessage;
    private final by7 mOnItemVisibilityChangedDelegate;
    private final gy7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(gx5 gx5Var) {
        this.mSelectedIndex = gx5Var.b;
        this.mItems = pnh.a(gx5Var.a);
        this.mNoItemsMessage = gx5Var.e;
        this.mOnSelectedDelegate = gx5Var.c;
        this.mOnItemVisibilityChangedDelegate = gx5Var.d;
    }

    public static wx7 getOnClickDelegate(fx5 fx5Var) {
        if (fx5Var instanceof Row) {
            return ((Row) fx5Var).getOnClickDelegate();
        }
        if (fx5Var instanceof GridItem) {
            return ((GridItem) fx5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(fx5 fx5Var) {
        if (fx5Var instanceof Row) {
            return ((Row) fx5Var).getToggle();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemList)) {
            return false;
        }
        ItemList itemList = (ItemList) obj;
        if (this.mSelectedIndex == itemList.mSelectedIndex && Objects.equals(this.mItems, itemList.mItems)) {
            if (Boolean.valueOf(this.mOnSelectedDelegate == null).equals(Boolean.valueOf(itemList.mOnSelectedDelegate == null))) {
                if (Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null).equals(Boolean.valueOf(itemList.mOnItemVisibilityChangedDelegate == null)) && Objects.equals(this.mNoItemsMessage, itemList.mNoItemsMessage)) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<fx5> getItems() {
        List<fx5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public by7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public gy7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public gx5 toBuilder() {
        return new gx5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<fx5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return loa.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
