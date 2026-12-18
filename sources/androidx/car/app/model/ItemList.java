package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<i56> mItems;
    private final CarText mNoItemsMessage;
    private final y68 mOnItemVisibilityChangedDelegate;
    private final d78 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(j56 j56Var) {
        this.mSelectedIndex = j56Var.b;
        this.mItems = yje.a(j56Var.a);
        this.mNoItemsMessage = j56Var.e;
        this.mOnSelectedDelegate = j56Var.c;
        this.mOnItemVisibilityChangedDelegate = j56Var.d;
    }

    public static t68 getOnClickDelegate(i56 i56Var) {
        if (i56Var instanceof Row) {
            return ((Row) i56Var).getOnClickDelegate();
        }
        if (i56Var instanceof GridItem) {
            return ((GridItem) i56Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(i56 i56Var) {
        if (i56Var instanceof Row) {
            return ((Row) i56Var).getToggle();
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

    public List<i56> getItems() {
        List<i56> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public y68 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public d78 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public j56 toBuilder() {
        return new j56(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<i56> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return cyb.h(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
