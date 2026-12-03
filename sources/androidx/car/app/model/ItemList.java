package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<nx5> mItems;
    private final CarText mNoItemsMessage;
    private final bx7 mOnItemVisibilityChangedDelegate;
    private final fx7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(ox5 ox5Var) {
        this.mSelectedIndex = ox5Var.b;
        this.mItems = k3e.a(ox5Var.a);
        this.mNoItemsMessage = ox5Var.e;
        this.mOnSelectedDelegate = ox5Var.c;
        this.mOnItemVisibilityChangedDelegate = ox5Var.d;
    }

    public static ww7 getOnClickDelegate(nx5 nx5Var) {
        if (nx5Var instanceof Row) {
            return ((Row) nx5Var).getOnClickDelegate();
        }
        if (nx5Var instanceof GridItem) {
            return ((GridItem) nx5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(nx5 nx5Var) {
        if (nx5Var instanceof Row) {
            return ((Row) nx5Var).getToggle();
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

    public List<nx5> getItems() {
        List<nx5> list = this.mItems;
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

    public ox5 toBuilder() {
        return new ox5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<nx5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return dn9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
