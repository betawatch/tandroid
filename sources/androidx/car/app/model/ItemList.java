package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<tw5> mItems;
    private final CarText mNoItemsMessage;
    private final kw7 mOnItemVisibilityChangedDelegate;
    private final ow7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(uw5 uw5Var) {
        this.mSelectedIndex = uw5Var.b;
        this.mItems = j2e.a(uw5Var.a);
        this.mNoItemsMessage = uw5Var.e;
        this.mOnSelectedDelegate = uw5Var.c;
        this.mOnItemVisibilityChangedDelegate = uw5Var.d;
    }

    public static fw7 getOnClickDelegate(tw5 tw5Var) {
        if (tw5Var instanceof Row) {
            return ((Row) tw5Var).getOnClickDelegate();
        }
        if (tw5Var instanceof GridItem) {
            return ((GridItem) tw5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(tw5 tw5Var) {
        if (tw5Var instanceof Row) {
            return ((Row) tw5Var).getToggle();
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

    public List<tw5> getItems() {
        List<tw5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public kw7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public ow7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public uw5 toBuilder() {
        return new uw5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<tw5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return mm9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
