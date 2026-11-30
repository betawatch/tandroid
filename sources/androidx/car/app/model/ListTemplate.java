package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ListTemplate implements hob {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(z96 z96Var) {
        this.mIsLoading = z96Var.a;
        this.mTitle = z96Var.d;
        this.mHeaderAction = z96Var.e;
        this.mSingleList = z96Var.b;
        this.mSectionedLists = c1e.a(z96Var.c);
        this.mActionStrip = z96Var.f;
        this.mActions = c1e.a(z96Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        aa6 aa6Var = new aa6();
        aa6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), aa6Var), sectionedItemList.getHeader().toCharSequence()));
            if (aa6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, aa6 aa6Var) {
        vv5 vv5Var = new vv5(itemList);
        ArrayList arrayList = vv5Var.a;
        arrayList.clear();
        for (uv5 uv5Var : itemList.getItems()) {
            if (!(uv5Var instanceof ConversationItem)) {
                if (aa6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(uv5Var);
                arrayList.add(uv5Var);
                aa6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) uv5Var;
                if (aa6Var.a < 2) {
                    break;
                }
                ox2 ox2Var = new ox2(conversationItem);
                int i = aa6Var.a - 1;
                aa6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                ox2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(ox2Var));
                aa6Var.a -= min2;
            }
        }
        if (vv5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                llb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = vv5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                uv5 uv5Var2 = (uv5) obj;
                if (ItemList.getOnClickDelegate(uv5Var2) != null) {
                    llb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(uv5Var2) != null) {
                    llb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(vv5Var);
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

    public z96 toBuilder() {
        return new z96(this);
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
