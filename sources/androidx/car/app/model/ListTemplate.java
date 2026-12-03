package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ListTemplate implements hqb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(qb6 qb6Var) {
        this.mIsLoading = qb6Var.a;
        this.mTitle = qb6Var.d;
        this.mHeaderAction = qb6Var.e;
        this.mSingleList = qb6Var.b;
        this.mSectionedLists = j3e.a(qb6Var.c);
        this.mActionStrip = qb6Var.f;
        this.mActions = j3e.a(qb6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        rb6 rb6Var = new rb6();
        rb6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), rb6Var), sectionedItemList.getHeader().toCharSequence()));
            if (rb6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, rb6 rb6Var) {
        nx5 nx5Var = new nx5(itemList);
        ArrayList arrayList = nx5Var.a;
        arrayList.clear();
        for (mx5 mx5Var : itemList.getItems()) {
            if (!(mx5Var instanceof ConversationItem)) {
                if (rb6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(mx5Var);
                arrayList.add(mx5Var);
                rb6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) mx5Var;
                if (rb6Var.a < 2) {
                    break;
                }
                az2 az2Var = new az2(conversationItem);
                int i = rb6Var.a - 1;
                rb6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                az2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(az2Var));
                rb6Var.a -= min2;
            }
        }
        if (nx5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                jnb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = nx5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                mx5 mx5Var2 = (mx5) obj;
                if (ItemList.getOnClickDelegate(mx5Var2) != null) {
                    jnb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(mx5Var2) != null) {
                    jnb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(nx5Var);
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

    public qb6 toBuilder() {
        return new qb6(this);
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
