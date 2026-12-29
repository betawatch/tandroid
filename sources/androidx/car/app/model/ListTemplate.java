package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ListTemplate implements fie {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(se6 se6Var) {
        this.mIsLoading = se6Var.a;
        this.mTitle = se6Var.d;
        this.mHeaderAction = se6Var.e;
        this.mSingleList = se6Var.b;
        this.mSectionedLists = yeh.a(se6Var.c);
        this.mActionStrip = se6Var.f;
        this.mActions = yeh.a(se6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        te6 te6Var = new te6();
        te6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), te6Var), sectionedItemList.getHeader().toCharSequence()));
            if (te6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, te6 te6Var) {
        s06 s06Var = new s06(itemList);
        ArrayList arrayList = s06Var.a;
        arrayList.clear();
        for (r06 r06Var : itemList.getItems()) {
            if (!(r06Var instanceof ConversationItem)) {
                if (te6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(r06Var);
                arrayList.add(r06Var);
                te6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) r06Var;
                if (te6Var.a < 2) {
                    break;
                }
                az2 az2Var = new az2(conversationItem);
                int i = te6Var.a - 1;
                te6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                az2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(az2Var));
                te6Var.a -= min2;
            }
        }
        if (s06Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                rfe.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = s06Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                r06 r06Var2 = (r06) obj;
                if (ItemList.getOnClickDelegate(r06Var2) != null) {
                    rfe.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(r06Var2) != null) {
                    rfe.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(s06Var);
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

    public se6 toBuilder() {
        return new se6(this);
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
