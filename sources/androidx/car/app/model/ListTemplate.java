package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ListTemplate implements vrb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(cc6 cc6Var) {
        this.mIsLoading = cc6Var.a;
        this.mTitle = cc6Var.d;
        this.mHeaderAction = cc6Var.e;
        this.mSingleList = cc6Var.b;
        this.mSectionedLists = z4e.a(cc6Var.c);
        this.mActionStrip = cc6Var.f;
        this.mActions = z4e.a(cc6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        dc6 dc6Var = new dc6();
        dc6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), dc6Var), sectionedItemList.getHeader().toCharSequence()));
            if (dc6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, dc6 dc6Var) {
        xx5 xx5Var = new xx5(itemList);
        ArrayList arrayList = xx5Var.a;
        arrayList.clear();
        for (wx5 wx5Var : itemList.getItems()) {
            if (!(wx5Var instanceof ConversationItem)) {
                if (dc6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(wx5Var);
                arrayList.add(wx5Var);
                dc6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) wx5Var;
                if (dc6Var.a < 2) {
                    break;
                }
                az2 az2Var = new az2(conversationItem);
                int i = dc6Var.a - 1;
                dc6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                az2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(az2Var));
                dc6Var.a -= min2;
            }
        }
        if (xx5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                xob.c("A selectable list cannot be empty");
                return null;
            }
            int i2 = xx5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                wx5 wx5Var2 = (wx5) obj;
                if (ItemList.getOnClickDelegate(wx5Var2) != null) {
                    xob.c("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(wx5Var2) != null) {
                    xob.c("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(xx5Var);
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

    public cc6 toBuilder() {
        return new cc6(this);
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
