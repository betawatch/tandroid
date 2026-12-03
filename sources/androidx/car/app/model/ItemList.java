package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<ox5> mItems;
    private final CarText mNoItemsMessage;
    private final bx7 mOnItemVisibilityChangedDelegate;
    private final fx7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(px5 px5Var) {
        this.mSelectedIndex = px5Var.b;
        this.mItems = j3e.a(px5Var.a);
        this.mNoItemsMessage = px5Var.e;
        this.mOnSelectedDelegate = px5Var.c;
        this.mOnItemVisibilityChangedDelegate = px5Var.d;
    }

    public static ww7 getOnClickDelegate(ox5 ox5Var) {
        if (ox5Var instanceof Row) {
            return ((Row) ox5Var).getOnClickDelegate();
        }
        if (ox5Var instanceof GridItem) {
            return ((GridItem) ox5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(ox5 ox5Var) {
        if (ox5Var instanceof Row) {
            return ((Row) ox5Var).getToggle();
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

    public List<ox5> getItems() {
        List<ox5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public bx7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public fx7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public px5 toBuilder() {
        return new px5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<ox5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return ep9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
