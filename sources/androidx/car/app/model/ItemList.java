package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<uv5> mItems;
    private final CarText mNoItemsMessage;
    private final gv7 mOnItemVisibilityChangedDelegate;
    private final kv7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(vv5 vv5Var) {
        this.mSelectedIndex = vv5Var.b;
        this.mItems = c1e.a(vv5Var.a);
        this.mNoItemsMessage = vv5Var.e;
        this.mOnSelectedDelegate = vv5Var.c;
        this.mOnItemVisibilityChangedDelegate = vv5Var.d;
    }

    public static bv7 getOnClickDelegate(uv5 uv5Var) {
        if (uv5Var instanceof Row) {
            return ((Row) uv5Var).getOnClickDelegate();
        }
        if (uv5Var instanceof GridItem) {
            return ((GridItem) uv5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(uv5 uv5Var) {
        if (uv5Var instanceof Row) {
            return ((Row) uv5Var).getToggle();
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

    public List<uv5> getItems() {
        List<uv5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public gv7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public kv7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public vv5 toBuilder() {
        return new vv5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<uv5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return jl9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
