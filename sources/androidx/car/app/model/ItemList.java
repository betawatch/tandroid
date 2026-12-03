package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<mx5> mItems;
    private final CarText mNoItemsMessage;
    private final ax7 mOnItemVisibilityChangedDelegate;
    private final ex7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(nx5 nx5Var) {
        this.mSelectedIndex = nx5Var.b;
        this.mItems = j3e.a(nx5Var.a);
        this.mNoItemsMessage = nx5Var.e;
        this.mOnSelectedDelegate = nx5Var.c;
        this.mOnItemVisibilityChangedDelegate = nx5Var.d;
    }

    public static vw7 getOnClickDelegate(mx5 mx5Var) {
        if (mx5Var instanceof Row) {
            return ((Row) mx5Var).getOnClickDelegate();
        }
        if (mx5Var instanceof GridItem) {
            return ((GridItem) mx5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(mx5 mx5Var) {
        if (mx5Var instanceof Row) {
            return ((Row) mx5Var).getToggle();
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

    public List<mx5> getItems() {
        List<mx5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public ax7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public ex7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public nx5 toBuilder() {
        return new nx5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<mx5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return cn9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
