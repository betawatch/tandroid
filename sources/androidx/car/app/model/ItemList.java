package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<gz5> mItems;
    private final CarText mNoItemsMessage;
    private final wz7 mOnItemVisibilityChangedDelegate;
    private final a08 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(hz5 hz5Var) {
        this.mSelectedIndex = hz5Var.b;
        this.mItems = x5e.a(hz5Var.a);
        this.mNoItemsMessage = hz5Var.e;
        this.mOnSelectedDelegate = hz5Var.c;
        this.mOnItemVisibilityChangedDelegate = hz5Var.d;
    }

    public static rz7 getOnClickDelegate(gz5 gz5Var) {
        if (gz5Var instanceof Row) {
            return ((Row) gz5Var).getOnClickDelegate();
        }
        if (gz5Var instanceof GridItem) {
            return ((GridItem) gz5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(gz5 gz5Var) {
        if (gz5Var instanceof Row) {
            return ((Row) gz5Var).getToggle();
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

    public List<gz5> getItems() {
        List<gz5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public wz7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public a08 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public hz5 toBuilder() {
        return new hz5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<gz5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return op9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
