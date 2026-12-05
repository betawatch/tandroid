package androidx.car.app.model;

import j$.util.Objects;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ItemList {
    private final List<wx5> mItems;
    private final CarText mNoItemsMessage;
    private final ky7 mOnItemVisibilityChangedDelegate;
    private final oy7 mOnSelectedDelegate;
    private final int mSelectedIndex;

    public ItemList(xx5 xx5Var) {
        this.mSelectedIndex = xx5Var.b;
        this.mItems = z4e.a(xx5Var.a);
        this.mNoItemsMessage = xx5Var.e;
        this.mOnSelectedDelegate = xx5Var.c;
        this.mOnItemVisibilityChangedDelegate = xx5Var.d;
    }

    public static fy7 getOnClickDelegate(wx5 wx5Var) {
        if (wx5Var instanceof Row) {
            return ((Row) wx5Var).getOnClickDelegate();
        }
        if (wx5Var instanceof GridItem) {
            return ((GridItem) wx5Var).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(wx5 wx5Var) {
        if (wx5Var instanceof Row) {
            return ((Row) wx5Var).getToggle();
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

    public List<wx5> getItems() {
        List<wx5> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public ky7 getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public oy7 getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public xx5 toBuilder() {
        return new xx5(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ items: ");
        List<wx5> list = this.mItems;
        sb.append(list != null ? list.toString() : null);
        sb.append(", selected: ");
        return io9.k(sb, this.mSelectedIndex, "]");
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
