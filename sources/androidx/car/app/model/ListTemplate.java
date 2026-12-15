package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ListTemplate implements sub {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(me6 me6Var) {
        this.mIsLoading = me6Var.a;
        this.mTitle = me6Var.d;
        this.mHeaderAction = me6Var.e;
        this.mSingleList = me6Var.b;
        this.mSectionedLists = z7e.a(me6Var.c);
        this.mActionStrip = me6Var.f;
        this.mActions = z7e.a(me6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        ne6 ne6Var = new ne6();
        ne6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), ne6Var), sectionedItemList.getHeader().toCharSequence()));
            if (ne6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, ne6 ne6Var) {
        g06 g06Var = new g06(itemList);
        ArrayList arrayList = g06Var.a;
        arrayList.clear();
        for (f06 f06Var : itemList.getItems()) {
            if (!(f06Var instanceof ConversationItem)) {
                if (ne6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(f06Var);
                arrayList.add(f06Var);
                ne6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) f06Var;
                if (ne6Var.a < 2) {
                    break;
                }
                uz2 uz2Var = new uz2(conversationItem);
                int i = ne6Var.a - 1;
                ne6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                uz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(uz2Var));
                ne6Var.a -= min2;
            }
        }
        if (g06Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                vrb.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = g06Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                f06 f06Var2 = (f06) obj;
                if (ItemList.getOnClickDelegate(f06Var2) != null) {
                    vrb.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(f06Var2) != null) {
                    vrb.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(g06Var);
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

    public me6 toBuilder() {
        return new me6(this);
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
