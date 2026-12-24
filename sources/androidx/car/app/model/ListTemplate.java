package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ListTemplate implements s4c {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(zk6 zk6Var) {
        this.mIsLoading = zk6Var.a;
        this.mTitle = zk6Var.d;
        this.mHeaderAction = zk6Var.e;
        this.mSingleList = zk6Var.b;
        this.mSectionedLists = ome.a(zk6Var.c);
        this.mActionStrip = zk6Var.f;
        this.mActions = ome.a(zk6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        al6 al6Var = new al6();
        al6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), al6Var), sectionedItemList.getHeader().toCharSequence()));
            if (al6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, al6 al6Var) {
        r66 r66Var = new r66(itemList);
        ArrayList arrayList = r66Var.a;
        arrayList.clear();
        for (q66 q66Var : itemList.getItems()) {
            if (!(q66Var instanceof ConversationItem)) {
                if (al6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(q66Var);
                arrayList.add(q66Var);
                al6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) q66Var;
                if (al6Var.a < 2) {
                    break;
                }
                b23 b23Var = new b23(conversationItem);
                int i = al6Var.a - 1;
                al6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                b23Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(b23Var));
                al6Var.a -= min2;
            }
        }
        if (r66Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                w5c.h("A selectable list cannot be empty");
                return null;
            }
            int i2 = r66Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                q66 q66Var2 = (q66) obj;
                if (ItemList.getOnClickDelegate(q66Var2) != null) {
                    w5c.h("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(q66Var2) != null) {
                    w5c.h("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(r66Var);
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

    public zk6 toBuilder() {
        return new zk6(this);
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
