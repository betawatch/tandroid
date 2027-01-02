package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ListTemplate implements mre {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(b96 b96Var) {
        this.mIsLoading = b96Var.a;
        this.mTitle = b96Var.d;
        this.mHeaderAction = b96Var.e;
        this.mSingleList = b96Var.b;
        this.mSectionedLists = onh.a(b96Var.c);
        this.mActionStrip = b96Var.f;
        this.mActions = onh.a(b96Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        c96 c96Var = new c96();
        c96Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), c96Var), sectionedItemList.getHeader().toCharSequence()));
            if (c96Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, c96 c96Var) {
        ev5 ev5Var = new ev5(itemList);
        ArrayList arrayList = ev5Var.a;
        arrayList.clear();
        for (dv5 dv5Var : itemList.getItems()) {
            if (!(dv5Var instanceof ConversationItem)) {
                if (c96Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(dv5Var);
                arrayList.add(dv5Var);
                c96Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) dv5Var;
                if (c96Var.a < 2) {
                    break;
                }
                mw2 mw2Var = new mw2(conversationItem);
                int i = c96Var.a - 1;
                c96Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                mw2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(mw2Var));
                c96Var.a -= min2;
            }
        }
        if (ev5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                fce.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = ev5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                dv5 dv5Var2 = (dv5) obj;
                if (ItemList.getOnClickDelegate(dv5Var2) != null) {
                    fce.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(dv5Var2) != null) {
                    fce.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(ev5Var);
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

    public b96 toBuilder() {
        return new b96(this);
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
