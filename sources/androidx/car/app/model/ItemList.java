package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<c06> mItems;
    private final CarText mNoItemsMessage;
    private final l08 mOnItemVisibilityChangedDelegate;
    private final p08 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(d06 d06Var) {
        this.mSelectedIndex = d06Var.b;
        this.mItems = v7e.a(d06Var.a);
        this.mNoItemsMessage = d06Var.e;
        this.mOnSelectedDelegate = d06Var.c;
        this.mOnItemVisibilityChangedDelegate = d06Var.d;
    }

    public static g08 getOnClickDelegate(c06 c06Var) {
        if (c06Var instanceof Row) {
            return ((Row) c06Var).getOnClickDelegate();
        }
        if (c06Var instanceof GridItem) {
            return ((GridItem) c06Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(c06 c06Var) {
        if (c06Var instanceof Row) {
            return ((Row) c06Var).getToggle();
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

    public List<c06> getItems() {
        List<c06> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public l08 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public p08 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public d06 toBuilder() {
        return new d06(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<c06> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return ps9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
