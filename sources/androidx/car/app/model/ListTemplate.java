package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ListTemplate implements hre {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(eb6 eb6Var) {
        this.mIsLoading = eb6Var.a;
        this.mTitle = eb6Var.d;
        this.mHeaderAction = eb6Var.e;
        this.mSingleList = eb6Var.b;
        this.mSectionedLists = pnh.a(eb6Var.c);
        this.mActionStrip = eb6Var.f;
        this.mActions = pnh.a(eb6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        fb6 fb6Var = new fb6();
        fb6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), fb6Var), sectionedItemList.getHeader().toCharSequence()));
            if (fb6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, fb6 fb6Var) {
        gx5 gx5Var = new gx5(itemList);
        ArrayList arrayList = gx5Var.a;
        arrayList.clear();
        for (fx5 fx5Var : itemList.getItems()) {
            if (!(fx5Var instanceof ConversationItem)) {
                if (fb6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(fx5Var);
                arrayList.add(fx5Var);
                fb6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) fx5Var;
                if (fb6Var.a < 2) {
                    break;
                }
                lx2 lx2Var = new lx2(conversationItem);
                int i = fb6Var.a - 1;
                fb6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                lx2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(lx2Var));
                fb6Var.a -= min2;
            }
        }
        if (gx5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                une.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = gx5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                fx5 fx5Var2 = (fx5) obj;
                if (ItemList.getOnClickDelegate(fx5Var2) != null) {
                    une.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(fx5Var2) != null) {
                    une.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(gx5Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListTemplate)) {
            return false;
        }
        ListTemplate listTemplate = (ListTemplate) obj;
        return this.mIsLoading == listTemplate.mIsLoading && Objects.equals(this.mTitle, listTemplate.mTitle) && Objects.equals(this.mHeaderAction, listTemplate.mHeaderAction) && Objects.equals(this.mSingleList, listTemplate.mSingleList) && Objects.equals(this.mSectionedLists, listTemplate.mSectionedLists) && Objects.equals(this.mActionStrip, listTemplate.mActionStrip) && Objects.equals(this.mActions, listTemplate.mActions);
    }

    public ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public List<SectionedItemList> getSectionedLists() {
        List<SectionedItemList> list = this.mSectionedLists;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public ItemList getSingleList() {
        return this.mSingleList;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mIsLoading), this.mTitle, this.mHeaderAction, this.mSingleList, this.mSectionedLists, this.mActionStrip);
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public eb6 toBuilder() {
        return new eb6(this);
    }

    public String toString() {
        return "ListTemplate";
    }

    private ListTemplate() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mHeaderAction = null;
        this.mSingleList = null;
        List list = Collections.EMPTY_LIST;
        this.mSectionedLists = list;
        this.mActionStrip = null;
        this.mActions = list;
    }
}
