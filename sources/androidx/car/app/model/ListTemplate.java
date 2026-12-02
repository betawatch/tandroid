package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

    public ListTemplate(rb6 rb6Var) {
        this.mIsLoading = rb6Var.a;
        this.mTitle = rb6Var.d;
        this.mHeaderAction = rb6Var.e;
        this.mSingleList = rb6Var.b;
        this.mSectionedLists = k3e.a(rb6Var.c);
        this.mActionStrip = rb6Var.f;
        this.mActions = k3e.a(rb6Var.g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        sb6 sb6Var = new sb6();
        sb6Var.a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), sb6Var), sectionedItemList.getHeader().toCharSequence()));
            if (sb6Var.a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, sb6 sb6Var) {
        ox5 ox5Var = new ox5(itemList);
        ArrayList arrayList = ox5Var.a;
        arrayList.clear();
        for (nx5 nx5Var : itemList.getItems()) {
            if (!(nx5Var instanceof ConversationItem)) {
                if (sb6Var.a < 1) {
                    break;
                }
                Objects.requireNonNull(nx5Var);
                arrayList.add(nx5Var);
                sb6Var.a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) nx5Var;
                if (sb6Var.a < 2) {
                    break;
                }
                az2 az2Var = new az2(conversationItem);
                int i = sb6Var.a - 1;
                sb6Var.a = i;
                int min = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int min2 = Math.min(size, min);
                az2Var.f = conversationItem.getMessages().subList(size - min2, size);
                arrayList.add(new ConversationItem(az2Var));
                sb6Var.a -= min2;
            }
        }
        if (ox5Var.c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                knb.g("A selectable list cannot be empty");
                return null;
            }
            int i2 = ox5Var.b;
            if (i2 >= size2) {
                throw new IllegalStateException("The selected item index (" + i2 + ") is larger than the size of the list (" + size2 + ")");
            }
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                nx5 nx5Var2 = (nx5) obj;
                if (ItemList.getOnClickDelegate(nx5Var2) != null) {
                    knb.g("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(nx5Var2) != null) {
                    knb.g("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(ox5Var);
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

    public rb6 toBuilder() {
        return new rb6(this);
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
