package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ListTemplate implements zmb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(w86 w86Var) {
        this.mIsLoading = w86Var.a;
        this.mTitle = w86Var.d;
        this.mHeaderAction = w86Var.e;
        this.mSingleList = w86Var.b;
        this.mSectionedLists = dzd.a(w86Var.c);
        this.mActionStrip = w86Var.f;
        this.mActions = dzd.a(w86Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        x86 x86Var = new x86();
        x86Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), x86Var), sectionedItemList.getHeader().toCharSequence()));
            if (x86Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, x86 x86Var) {
        su5 su5Var = new su5(itemList);
        ArrayList arrayList = su5Var.a;
        arrayList.clear();
        for (ru5 ru5Var : itemList.getItems()) {
            if (!(ru5Var instanceof ConversationItem)) {
                if (x86Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(ru5Var);
                arrayList.add(ru5Var);
                x86Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) ru5Var;
                if (x86Var.a < 2) {
                    break;
                }
                mx2 mx2Var = new mx2(conversationItem);
                int i = x86Var.a - 1;
                x86Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                mx2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(mx2Var));
                x86Var.a -= min2;
            }
        }
        if (su5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                wtb.i("A selectable list cannot be empty");
                return null;
            }
            int i2 = su5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                ru5 ru5Var2 = (ru5) obj;
                if (ItemList.getOnClickDelegate(ru5Var2) != null) {
                    wtb.i("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(ru5Var2) != null) {
                    wtb.i("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(su5Var);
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

    public w86 toBuilder() {
        return new w86(this);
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
