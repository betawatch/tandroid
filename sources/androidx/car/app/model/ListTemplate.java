package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ListTemplate implements iqb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(sb6 sb6Var) {
        this.mIsLoading = sb6Var.a;
        this.mTitle = sb6Var.d;
        this.mHeaderAction = sb6Var.e;
        this.mSingleList = sb6Var.b;
        this.mSectionedLists = j3e.a(sb6Var.c);
        this.mActionStrip = sb6Var.f;
        this.mActions = j3e.a(sb6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        tb6 tb6Var = new tb6();
        tb6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), tb6Var), sectionedItemList.getHeader().toCharSequence()));
            if (tb6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, tb6 tb6Var) {
        px5 px5Var = new px5(itemList);
        ArrayList arrayList = px5Var.a;
        arrayList.clear();
        for (ox5 ox5Var : itemList.getItems()) {
            if (!(ox5Var instanceof ConversationItem)) {
                if (tb6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(ox5Var);
                arrayList.add(ox5Var);
                tb6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) ox5Var;
                if (tb6Var.a < 2) {
                    break;
                }
                bz2 bz2Var = new bz2(conversationItem);
                int i = tb6Var.a - 1;
                tb6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                bz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(bz2Var));
                tb6Var.a -= min2;
            }
        }
        if (px5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                knb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = px5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                ox5 ox5Var2 = (ox5) obj;
                if (ItemList.getOnClickDelegate(ox5Var2) != null) {
                    knb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(ox5Var2) != null) {
                    knb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(px5Var);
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

    public sb6 toBuilder() {
        return new sb6(this);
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
