package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ListTemplate implements tsb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(ld6 ld6Var) {
        this.mIsLoading = ld6Var.a;
        this.mTitle = ld6Var.d;
        this.mHeaderAction = ld6Var.e;
        this.mSingleList = ld6Var.b;
        this.mSectionedLists = q5e.a(ld6Var.c);
        this.mActionStrip = ld6Var.f;
        this.mActions = q5e.a(ld6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        md6 md6Var = new md6();
        md6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), md6Var), sectionedItemList.getHeader().toCharSequence()));
            if (md6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, md6 md6Var) {
        fz5 fz5Var = new fz5(itemList);
        ArrayList arrayList = fz5Var.a;
        arrayList.clear();
        for (ez5 ez5Var : itemList.getItems()) {
            if (!(ez5Var instanceof ConversationItem)) {
                if (md6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(ez5Var);
                arrayList.add(ez5Var);
                md6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) ez5Var;
                if (md6Var.a < 2) {
                    break;
                }
                hz2 hz2Var = new hz2(conversationItem);
                int i = md6Var.a - 1;
                md6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                hz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(hz2Var));
                md6Var.a -= min2;
            }
        }
        if (fz5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                xpb.d("A selectable list cannot be empty");
                return null;
            }
            int i2 = fz5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                ez5 ez5Var2 = (ez5) obj;
                if (ItemList.getOnClickDelegate(ez5Var2) != null) {
                    xpb.d("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(ez5Var2) != null) {
                    xpb.d("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(fz5Var);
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

    public ld6 toBuilder() {
        return new ld6(this);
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
