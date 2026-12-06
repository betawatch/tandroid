package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ListTemplate implements csb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(hc6 hc6Var) {
        this.mIsLoading = hc6Var.a;
        this.mTitle = hc6Var.d;
        this.mHeaderAction = hc6Var.e;
        this.mSingleList = hc6Var.b;
        this.mSectionedLists = e5e.a(hc6Var.c);
        this.mActionStrip = hc6Var.f;
        this.mActions = e5e.a(hc6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        ic6 ic6Var = new ic6();
        ic6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), ic6Var), sectionedItemList.getHeader().toCharSequence()));
            if (ic6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, ic6 ic6Var) {
        cy5 cy5Var = new cy5(itemList);
        ArrayList arrayList = cy5Var.a;
        arrayList.clear();
        for (by5 by5Var : itemList.getItems()) {
            if (!(by5Var instanceof ConversationItem)) {
                if (ic6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(by5Var);
                arrayList.add(by5Var);
                ic6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) by5Var;
                if (ic6Var.a < 2) {
                    break;
                }
                fz2 fz2Var = new fz2(conversationItem);
                int i = ic6Var.a - 1;
                ic6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                fz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(fz2Var));
                ic6Var.a -= min2;
            }
        }
        if (cy5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                fpb.c("A selectable list cannot be empty");
                return null;
            }
            int i2 = cy5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                by5 by5Var2 = (by5) obj;
                if (ItemList.getOnClickDelegate(by5Var2) != null) {
                    fpb.c("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(by5Var2) != null) {
                    fpb.c("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(cy5Var);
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

    public hc6 toBuilder() {
        return new hc6(this);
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
