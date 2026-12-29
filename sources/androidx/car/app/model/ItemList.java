package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<r06> mItems;
    private final CarText mNoItemsMessage;
    private final j28 mOnItemVisibilityChangedDelegate;
    private final o28 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(s06 s06Var) {
        this.mSelectedIndex = s06Var.b;
        this.mItems = yeh.a(s06Var.a);
        this.mNoItemsMessage = s06Var.e;
        this.mOnSelectedDelegate = s06Var.c;
        this.mOnItemVisibilityChangedDelegate = s06Var.d;
    }

    public static e28 getOnClickDelegate(r06 r06Var) {
        if (r06Var instanceof Row) {
            return ((Row) r06Var).getOnClickDelegate();
        }
        if (r06Var instanceof GridItem) {
            return ((GridItem) r06Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(r06 r06Var) {
        if (r06Var instanceof Row) {
            return ((Row) r06Var).getToggle();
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

    public List<r06> getItems() {
        List<r06> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public j28 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public o28 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public s06 toBuilder() {
        return new s06(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<r06> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return mob.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
