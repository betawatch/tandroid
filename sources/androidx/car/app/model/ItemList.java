package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<n66> mItems;
    private final CarText mNoItemsMessage;
    private final q78 mOnItemVisibilityChangedDelegate;
    private final v78 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(o66 o66Var) {
        this.mSelectedIndex = o66Var.b;
        this.mItems = lle.a(o66Var.a);
        this.mNoItemsMessage = o66Var.e;
        this.mOnSelectedDelegate = o66Var.c;
        this.mOnItemVisibilityChangedDelegate = o66Var.d;
    }

    public static l78 getOnClickDelegate(n66 n66Var) {
        if (n66Var instanceof Row) {
            return ((Row) n66Var).getOnClickDelegate();
        }
        if (n66Var instanceof GridItem) {
            return ((GridItem) n66Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(n66 n66Var) {
        if (n66Var instanceof Row) {
            return ((Row) n66Var).getToggle();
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

    public List<n66> getItems() {
        List<n66> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public q78 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public v78 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public o66 toBuilder() {
        return new o66(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<n66> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return bxb.j(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
