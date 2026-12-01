package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ListTemplate implements npb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(xa6 xa6Var) {
        this.mIsLoading = xa6Var.a;
        this.mTitle = xa6Var.d;
        this.mHeaderAction = xa6Var.e;
        this.mSingleList = xa6Var.b;
        this.mSectionedLists = j2e.a(xa6Var.c);
        this.mActionStrip = xa6Var.f;
        this.mActions = j2e.a(xa6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        ya6 ya6Var = new ya6();
        ya6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), ya6Var), sectionedItemList.getHeader().toCharSequence()));
            if (ya6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, ya6 ya6Var) {
        uw5 uw5Var = new uw5(itemList);
        ArrayList arrayList = uw5Var.a;
        arrayList.clear();
        for (tw5 tw5Var : itemList.getItems()) {
            if (!(tw5Var instanceof ConversationItem)) {
                if (ya6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(tw5Var);
                arrayList.add(tw5Var);
                ya6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) tw5Var;
                if (ya6Var.a < 2) {
                    break;
                }
                hy2 hy2Var = new hy2(conversationItem);
                int i = ya6Var.a - 1;
                ya6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                hy2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(hy2Var));
                ya6Var.a -= min2;
            }
        }
        if (uw5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                qmb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = uw5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                tw5 tw5Var2 = (tw5) obj;
                if (ItemList.getOnClickDelegate(tw5Var2) != null) {
                    qmb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(tw5Var2) != null) {
                    qmb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(uw5Var);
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

    public xa6 toBuilder() {
        return new xa6(this);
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
