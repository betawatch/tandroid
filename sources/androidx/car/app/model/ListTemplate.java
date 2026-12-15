package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ListTemplate implements hub {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(he6 he6Var) {
        this.mIsLoading = he6Var.a;
        this.mTitle = he6Var.d;
        this.mHeaderAction = he6Var.e;
        this.mSingleList = he6Var.b;
        this.mSectionedLists = l7e.a(he6Var.c);
        this.mActionStrip = he6Var.f;
        this.mActions = l7e.a(he6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        ie6 ie6Var = new ie6();
        ie6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), ie6Var), sectionedItemList.getHeader().toCharSequence()));
            if (ie6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, ie6 ie6Var) {
        b06 b06Var = new b06(itemList);
        ArrayList arrayList = b06Var.a;
        arrayList.clear();
        for (a06 a06Var : itemList.getItems()) {
            if (!(a06Var instanceof ConversationItem)) {
                if (ie6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(a06Var);
                arrayList.add(a06Var);
                ie6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) a06Var;
                if (ie6Var.a < 2) {
                    break;
                }
                uz2 uz2Var = new uz2(conversationItem);
                int i = ie6Var.a - 1;
                ie6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                uz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(uz2Var));
                ie6Var.a -= min2;
            }
        }
        if (b06Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                irb.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = b06Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                a06 a06Var2 = (a06) obj;
                if (ItemList.getOnClickDelegate(a06Var2) != null) {
                    irb.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(a06Var2) != null) {
                    irb.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(b06Var);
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

    public he6 toBuilder() {
        return new he6(this);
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
