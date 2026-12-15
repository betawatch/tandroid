package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<d06> mItems;
    private final CarText mNoItemsMessage;
    private final m08 mOnItemVisibilityChangedDelegate;
    private final q08 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(e06 e06Var) {
        this.mSelectedIndex = e06Var.b;
        this.mItems = x7e.a(e06Var.a);
        this.mNoItemsMessage = e06Var.e;
        this.mOnSelectedDelegate = e06Var.c;
        this.mOnItemVisibilityChangedDelegate = e06Var.d;
    }

    public static h08 getOnClickDelegate(d06 d06Var) {
        if (d06Var instanceof Row) {
            return ((Row) d06Var).getOnClickDelegate();
        }
        if (d06Var instanceof GridItem) {
            return ((GridItem) d06Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(d06 d06Var) {
        if (d06Var instanceof Row) {
            return ((Row) d06Var).getToggle();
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

    public List<d06> getItems() {
        List<d06> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public m08 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public q08 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public e06 toBuilder() {
        return new e06(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<d06> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return qs9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
