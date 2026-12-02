package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ListTemplate implements ppb {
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
        this.mSectionedLists = k2e.a(xa6Var.c);
        this.mActionStrip = xa6Var.f;
        this.mActions = k2e.a(xa6Var.g);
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
        tw5 tw5Var = new tw5(itemList);
        ArrayList arrayList = tw5Var.a;
        arrayList.clear();
        for (sw5 sw5Var : itemList.getItems()) {
            if (!(sw5Var instanceof ConversationItem)) {
                if (ya6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(sw5Var);
                arrayList.add(sw5Var);
                ya6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) sw5Var;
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
        if (tw5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                rmb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = tw5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                sw5 sw5Var2 = (sw5) obj;
                if (ItemList.getOnClickDelegate(sw5Var2) != null) {
                    rmb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(sw5Var2) != null) {
                    rmb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(tw5Var);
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
