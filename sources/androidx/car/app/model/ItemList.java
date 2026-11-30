package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<ru5> mItems;
    private final CarText mNoItemsMessage;
    private final yt7 mOnItemVisibilityChangedDelegate;
    private final cu7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(su5 su5Var) {
        this.mSelectedIndex = su5Var.b;
        this.mItems = dzd.a(su5Var.a);
        this.mNoItemsMessage = su5Var.e;
        this.mOnSelectedDelegate = su5Var.c;
        this.mOnItemVisibilityChangedDelegate = su5Var.d;
    }

    public static tt7 getOnClickDelegate(ru5 ru5Var) {
        if (ru5Var instanceof Row) {
            return ((Row) ru5Var).getOnClickDelegate();
        }
        if (ru5Var instanceof GridItem) {
            return ((GridItem) ru5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(ru5 ru5Var) {
        if (ru5Var instanceof Row) {
            return ((Row) ru5Var).getToggle();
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

    public List<ru5> getItems() {
        List<ru5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public yt7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public cu7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public su5 toBuilder() {
        return new su5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<ru5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return ck9.l(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
