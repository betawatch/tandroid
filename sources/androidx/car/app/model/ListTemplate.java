package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ListTemplate implements lnb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(r96 r96Var) {
        this.mIsLoading = r96Var.a;
        this.mTitle = r96Var.d;
        this.mHeaderAction = r96Var.e;
        this.mSingleList = r96Var.b;
        this.mSectionedLists = rzd.a(r96Var.c);
        this.mActionStrip = r96Var.f;
        this.mActions = rzd.a(r96Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        s96 s96Var = new s96();
        s96Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), s96Var), sectionedItemList.getHeader().toCharSequence()));
            if (s96Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, s96 s96Var) {
        nv5 nv5Var = new nv5(itemList);
        ArrayList arrayList = nv5Var.a;
        arrayList.clear();
        for (mv5 mv5Var : itemList.getItems()) {
            if (!(mv5Var instanceof ConversationItem)) {
                if (s96Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(mv5Var);
                arrayList.add(mv5Var);
                s96Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) mv5Var;
                if (s96Var.a < 2) {
                    break;
                }
                jy2 jy2Var = new jy2(conversationItem);
                int i = s96Var.a - 1;
                s96Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                jy2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(jy2Var));
                s96Var.a -= min2;
            }
        }
        if (nv5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                okb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = nv5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                mv5 mv5Var2 = (mv5) obj;
                if (ItemList.getOnClickDelegate(mv5Var2) != null) {
                    okb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(mv5Var2) != null) {
                    okb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(nv5Var);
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

    public r96 toBuilder() {
        return new r96(this);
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
