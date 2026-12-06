package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<by5> mItems;
    private final CarText mNoItemsMessage;
    private final ry7 mOnItemVisibilityChangedDelegate;
    private final vy7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(cy5 cy5Var) {
        this.mSelectedIndex = cy5Var.b;
        this.mItems = e5e.a(cy5Var.a);
        this.mNoItemsMessage = cy5Var.e;
        this.mOnSelectedDelegate = cy5Var.c;
        this.mOnItemVisibilityChangedDelegate = cy5Var.d;
    }

    public static my7 getOnClickDelegate(by5 by5Var) {
        if (by5Var instanceof Row) {
            return ((Row) by5Var).getOnClickDelegate();
        }
        if (by5Var instanceof GridItem) {
            return ((GridItem) by5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(by5 by5Var) {
        if (by5Var instanceof Row) {
            return ((Row) by5Var).getToggle();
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

    public List<by5> getItems() {
        List<by5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public ry7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public vy7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public cy5 toBuilder() {
        return new cy5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<by5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return to9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
