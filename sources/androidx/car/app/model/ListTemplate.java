package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ListTemplate implements ysb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(md6 md6Var) {
        this.mIsLoading = md6Var.a;
        this.mTitle = md6Var.d;
        this.mHeaderAction = md6Var.e;
        this.mSingleList = md6Var.b;
        this.mSectionedLists = x5e.a(md6Var.c);
        this.mActionStrip = md6Var.f;
        this.mActions = x5e.a(md6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        nd6 nd6Var = new nd6();
        nd6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), nd6Var), sectionedItemList.getHeader().toCharSequence()));
            if (nd6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, nd6 nd6Var) {
        hz5 hz5Var = new hz5(itemList);
        ArrayList arrayList = hz5Var.a;
        arrayList.clear();
        for (gz5 gz5Var : itemList.getItems()) {
            if (!(gz5Var instanceof ConversationItem)) {
                if (nd6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(gz5Var);
                arrayList.add(gz5Var);
                nd6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) gz5Var;
                if (nd6Var.a < 2) {
                    break;
                }
                kz2 kz2Var = new kz2(conversationItem);
                int i = nd6Var.a - 1;
                nd6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                kz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(kz2Var));
                nd6Var.a -= min2;
            }
        }
        if (hz5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                bqb.d("A selectable list cannot be empty");
                return null;
            }
            int i2 = hz5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                gz5 gz5Var2 = (gz5) obj;
                if (ItemList.getOnClickDelegate(gz5Var2) != null) {
                    bqb.d("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(gz5Var2) != null) {
                    bqb.d("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(hz5Var);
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

    public md6 toBuilder() {
        return new md6(this);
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
