package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ListTemplate implements xnd {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(tk6 tk6Var) {
        this.mIsLoading = tk6Var.a;
        this.mTitle = tk6Var.d;
        this.mHeaderAction = tk6Var.e;
        this.mSingleList = tk6Var.b;
        this.mSectionedLists = a6g.a(tk6Var.c);
        this.mActionStrip = tk6Var.f;
        this.mActions = a6g.a(tk6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        uk6 uk6Var = new uk6();
        uk6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), uk6Var), sectionedItemList.getHeader().toCharSequence()));
            if (uk6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, uk6 uk6Var) {
        j66 j66Var = new j66(itemList);
        ArrayList arrayList = j66Var.a;
        arrayList.clear();
        for (i66 i66Var : itemList.getItems()) {
            if (!(i66Var instanceof ConversationItem)) {
                if (uk6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(i66Var);
                arrayList.add(i66Var);
                uk6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) i66Var;
                if (uk6Var.a < 2) {
                    break;
                }
                t13 t13Var = new t13(conversationItem);
                int i = uk6Var.a - 1;
                uk6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                t13Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(t13Var));
                uk6Var.a -= min2;
            }
        }
        if (j66Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                dld.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = j66Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                i66 i66Var2 = (i66) obj;
                if (ItemList.getOnClickDelegate(i66Var2) != null) {
                    dld.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(i66Var2) != null) {
                    dld.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(j66Var);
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

    public tk6 toBuilder() {
        return new tk6(this);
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
