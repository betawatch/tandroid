package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<q06> mItems;
    private final CarText mNoItemsMessage;
    private final s08 mOnItemVisibilityChangedDelegate;
    private final x08 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(r06 r06Var) {
        this.mSelectedIndex = r06Var.b;
        this.mItems = jbh.a(r06Var.a);
        this.mNoItemsMessage = r06Var.e;
        this.mOnSelectedDelegate = r06Var.c;
        this.mOnItemVisibilityChangedDelegate = r06Var.d;
    }

    public static n08 getOnClickDelegate(q06 q06Var) {
        if (q06Var instanceof Row) {
            return ((Row) q06Var).getOnClickDelegate();
        }
        if (q06Var instanceof GridItem) {
            return ((GridItem) q06Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(q06 q06Var) {
        if (q06Var instanceof Row) {
            return ((Row) q06Var).getToggle();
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

    public List<q06> getItems() {
        List<q06> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public s08 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public x08 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public r06 toBuilder() {
        return new r06(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<q06> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return emb.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
