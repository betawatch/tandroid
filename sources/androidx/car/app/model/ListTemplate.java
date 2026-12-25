package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ListTemplate implements m3c {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(xk6 xk6Var) {
        this.mIsLoading = xk6Var.a;
        this.mTitle = xk6Var.d;
        this.mHeaderAction = xk6Var.e;
        this.mSingleList = xk6Var.b;
        this.mSectionedLists = lle.a(xk6Var.c);
        this.mActionStrip = xk6Var.f;
        this.mActions = lle.a(xk6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        yk6 yk6Var = new yk6();
        yk6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), yk6Var), sectionedItemList.getHeader().toCharSequence()));
            if (yk6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, yk6 yk6Var) {
        o66 o66Var = new o66(itemList);
        ArrayList arrayList = o66Var.a;
        arrayList.clear();
        for (n66 n66Var : itemList.getItems()) {
            if (!(n66Var instanceof ConversationItem)) {
                if (yk6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(n66Var);
                arrayList.add(n66Var);
                yk6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) n66Var;
                if (yk6Var.a < 2) {
                    break;
                }
                z13 z13Var = new z13(conversationItem);
                int i = yk6Var.a - 1;
                yk6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                z13Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(z13Var));
                yk6Var.a -= min2;
            }
        }
        if (o66Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                qac.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = o66Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                n66 n66Var2 = (n66) obj;
                if (ItemList.getOnClickDelegate(n66Var2) != null) {
                    qac.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(n66Var2) != null) {
                    qac.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(o66Var);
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

    public xk6 toBuilder() {
        return new xk6(this);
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
