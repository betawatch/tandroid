package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<f06> mItems;
    private final CarText mNoItemsMessage;
    private final o08 mOnItemVisibilityChangedDelegate;
    private final s08 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(g06 g06Var) {
        this.mSelectedIndex = g06Var.b;
        this.mItems = z7e.a(g06Var.a);
        this.mNoItemsMessage = g06Var.e;
        this.mOnSelectedDelegate = g06Var.c;
        this.mOnItemVisibilityChangedDelegate = g06Var.d;
    }

    public static j08 getOnClickDelegate(f06 f06Var) {
        if (f06Var instanceof Row) {
            return ((Row) f06Var).getOnClickDelegate();
        }
        if (f06Var instanceof GridItem) {
            return ((GridItem) f06Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(f06 f06Var) {
        if (f06Var instanceof Row) {
            return ((Row) f06Var).getToggle();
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

    public List<f06> getItems() {
        List<f06> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public o08 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public s08 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public g06 toBuilder() {
        return new g06(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<f06> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return ss9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
