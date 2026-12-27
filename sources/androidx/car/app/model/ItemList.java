package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<i66> mItems;
    private final CarText mNoItemsMessage;
    private final i88 mOnItemVisibilityChangedDelegate;
    private final n88 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(j66 j66Var) {
        this.mSelectedIndex = j66Var.b;
        this.mItems = a6g.a(j66Var.a);
        this.mNoItemsMessage = j66Var.e;
        this.mOnSelectedDelegate = j66Var.c;
        this.mOnItemVisibilityChangedDelegate = j66Var.d;
    }

    public static d88 getOnClickDelegate(i66 i66Var) {
        if (i66Var instanceof Row) {
            return ((Row) i66Var).getOnClickDelegate();
        }
        if (i66Var instanceof GridItem) {
            return ((GridItem) i66Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(i66 i66Var) {
        if (i66Var instanceof Row) {
            return ((Row) i66Var).getToggle();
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

    public List<i66> getItems() {
        List<i66> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public i88 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public n88 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public j66 toBuilder() {
        return new j66(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<i66> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return ayb.j(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
