package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ListTemplate implements omd {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(rk6 rk6Var) {
        this.mIsLoading = rk6Var.a;
        this.mTitle = rk6Var.d;
        this.mHeaderAction = rk6Var.e;
        this.mSingleList = rk6Var.b;
        this.mSectionedLists = s4g.a(rk6Var.c);
        this.mActionStrip = rk6Var.f;
        this.mActions = s4g.a(rk6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        sk6 sk6Var = new sk6();
        sk6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), sk6Var), sectionedItemList.getHeader().toCharSequence()));
            if (sk6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, sk6 sk6Var) {
        h66 h66Var = new h66(itemList);
        ArrayList arrayList = h66Var.a;
        arrayList.clear();
        for (g66 g66Var : itemList.getItems()) {
            if (!(g66Var instanceof ConversationItem)) {
                if (sk6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(g66Var);
                arrayList.add(g66Var);
                sk6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) g66Var;
                if (sk6Var.a < 2) {
                    break;
                }
                s13 s13Var = new s13(conversationItem);
                int i = sk6Var.a - 1;
                sk6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                s13Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(s13Var));
                sk6Var.a -= min2;
            }
        }
        if (h66Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                ujd.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = h66Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                g66 g66Var2 = (g66) obj;
                if (ItemList.getOnClickDelegate(g66Var2) != null) {
                    ujd.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(g66Var2) != null) {
                    ujd.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(h66Var);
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

    public rk6 toBuilder() {
        return new rk6(this);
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
