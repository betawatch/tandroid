package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<sw5> mItems;
    private final CarText mNoItemsMessage;
    private final lw7 mOnItemVisibilityChangedDelegate;
    private final pw7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(tw5 tw5Var) {
        this.mSelectedIndex = tw5Var.b;
        this.mItems = k2e.a(tw5Var.a);
        this.mNoItemsMessage = tw5Var.e;
        this.mOnSelectedDelegate = tw5Var.c;
        this.mOnItemVisibilityChangedDelegate = tw5Var.d;
    }

    public static gw7 getOnClickDelegate(sw5 sw5Var) {
        if (sw5Var instanceof Row) {
            return ((Row) sw5Var).getOnClickDelegate();
        }
        if (sw5Var instanceof GridItem) {
            return ((GridItem) sw5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(sw5 sw5Var) {
        if (sw5Var instanceof Row) {
            return ((Row) sw5Var).getToggle();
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

    public List<sw5> getItems() {
        List<sw5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public lw7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public pw7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public tw5 toBuilder() {
        return new tw5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<sw5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return nm9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
