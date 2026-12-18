package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ListTemplate implements r2c {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(qj6 qj6Var) {
        this.mIsLoading = qj6Var.a;
        this.mTitle = qj6Var.d;
        this.mHeaderAction = qj6Var.e;
        this.mSingleList = qj6Var.b;
        this.mSectionedLists = yje.a(qj6Var.c);
        this.mActionStrip = qj6Var.f;
        this.mActions = yje.a(qj6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        rj6 rj6Var = new rj6();
        rj6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), rj6Var), sectionedItemList.getHeader().toCharSequence()));
            if (rj6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, rj6 rj6Var) {
        j56 j56Var = new j56(itemList);
        ArrayList arrayList = j56Var.a;
        arrayList.clear();
        for (i56 i56Var : itemList.getItems()) {
            if (!(i56Var instanceof ConversationItem)) {
                if (rj6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(i56Var);
                arrayList.add(i56Var);
                rj6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) i56Var;
                if (rj6Var.a < 2) {
                    break;
                }
                z03 z03Var = new z03(conversationItem);
                int i = rj6Var.a - 1;
                rj6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                z03Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(z03Var));
                rj6Var.a -= min2;
            }
        }
        if (j56Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                wzb.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = j56Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                i56 i56Var2 = (i56) obj;
                if (ItemList.getOnClickDelegate(i56Var2) != null) {
                    wzb.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(i56Var2) != null) {
                    wzb.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(j56Var);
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

    public qj6 toBuilder() {
        return new qj6(this);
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
