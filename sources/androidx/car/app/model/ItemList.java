package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<ez5> mItems;
    private final CarText mNoItemsMessage;
    private final jz7 mOnItemVisibilityChangedDelegate;
    private final nz7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(fz5 fz5Var) {
        this.mSelectedIndex = fz5Var.b;
        this.mItems = q5e.a(fz5Var.a);
        this.mNoItemsMessage = fz5Var.e;
        this.mOnSelectedDelegate = fz5Var.c;
        this.mOnItemVisibilityChangedDelegate = fz5Var.d;
    }

    public static ez7 getOnClickDelegate(ez5 ez5Var) {
        if (ez5Var instanceof Row) {
            return ((Row) ez5Var).getOnClickDelegate();
        }
        if (ez5Var instanceof GridItem) {
            return ((GridItem) ez5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(ez5 ez5Var) {
        if (ez5Var instanceof Row) {
            return ((Row) ez5Var).getToggle();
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

    public List<ez5> getItems() {
        List<ez5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public jz7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public nz7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public fz5 toBuilder() {
        return new fz5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<ez5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return gp9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
