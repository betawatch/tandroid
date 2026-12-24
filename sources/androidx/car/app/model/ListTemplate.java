package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ListTemplate implements ywb {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    public ListTemplate(ye6 ye6Var) {
        this.mIsLoading = ye6Var.a;
        this.mTitle = ye6Var.d;
        this.mHeaderAction = ye6Var.e;
        this.mSingleList = ye6Var.b;
        this.mSectionedLists = zae.a(ye6Var.c);
        this.mActionStrip = ye6Var.f;
        this.mActions = zae.a(ye6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        ze6 ze6Var = new ze6();
        ze6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), ze6Var), sectionedItemList.getHeader().toCharSequence()));
            if (ze6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, ze6 ze6Var) {
        r06 r06Var = new r06(itemList);
        ArrayList arrayList = r06Var.a;
        arrayList.clear();
        for (q06 q06Var : itemList.getItems()) {
            if (!(q06Var instanceof ConversationItem)) {
                if (ze6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(q06Var);
                arrayList.add(q06Var);
                ze6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) q06Var;
                if (ze6Var.a < 2) {
                    break;
                }
                rz2 rz2Var = new rz2(conversationItem);
                int i = ze6Var.a - 1;
                ze6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                rz2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(rz2Var));
                ze6Var.a -= min2;
            }
        }
        if (r06Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                cub.b("A selectable list cannot be empty");
                return null;
            }
            int i2 = r06Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                q06 q06Var2 = (q06) obj;
                if (ItemList.getOnClickDelegate(q06Var2) != null) {
                    cub.b("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(q06Var2) != null) {
                    cub.b("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(r06Var);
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

    public ye6 toBuilder() {
        return new ye6(this);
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
