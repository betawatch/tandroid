package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<mv5> mItems;
    private final CarText mNoItemsMessage;
    private final iu7 mOnItemVisibilityChangedDelegate;
    private final mu7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(nv5 nv5Var) {
        this.mSelectedIndex = nv5Var.b;
        this.mItems = rzd.a(nv5Var.a);
        this.mNoItemsMessage = nv5Var.e;
        this.mOnSelectedDelegate = nv5Var.c;
        this.mOnItemVisibilityChangedDelegate = nv5Var.d;
    }

    public static du7 getOnClickDelegate(mv5 mv5Var) {
        if (mv5Var instanceof Row) {
            return ((Row) mv5Var).getOnClickDelegate();
        }
        if (mv5Var instanceof GridItem) {
            return ((GridItem) mv5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(mv5 mv5Var) {
        if (mv5Var instanceof Row) {
            return ((Row) mv5Var).getToggle();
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

    public List<mv5> getItems() {
        List<mv5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public iu7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public mu7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public nv5 toBuilder() {
        return new nv5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<mv5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return mk9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
