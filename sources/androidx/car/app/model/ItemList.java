package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<a06> mItems;
    private final CarText mNoItemsMessage;
    private final i08 mOnItemVisibilityChangedDelegate;
    private final m08 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(b06 b06Var) {
        this.mSelectedIndex = b06Var.b;
        this.mItems = l7e.a(b06Var.a);
        this.mNoItemsMessage = b06Var.e;
        this.mOnSelectedDelegate = b06Var.c;
        this.mOnItemVisibilityChangedDelegate = b06Var.d;
    }

    public static d08 getOnClickDelegate(a06 a06Var) {
        if (a06Var instanceof Row) {
            return ((Row) a06Var).getOnClickDelegate();
        }
        if (a06Var instanceof GridItem) {
            return ((GridItem) a06Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(a06 a06Var) {
        if (a06Var instanceof Row) {
            return ((Row) a06Var).getToggle();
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

    public List<a06> getItems() {
        List<a06> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public i08 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public m08 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public b06 toBuilder() {
        return new b06(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<a06> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return ms9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
