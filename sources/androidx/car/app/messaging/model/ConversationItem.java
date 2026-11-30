package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ConversationItem implements ru5 {
    private final List<Action> mActions;
    private final lx2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final z88 mSelf;
    private final CarText mTitle;

    public ConversationItem(mx2 mx2Var) {
        String str = mx2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = mx2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(mx2Var.c);
        this.mIcon = mx2Var.d;
        this.mIsGroupConversation = mx2Var.e;
        List<CarMessage> a = dzd.a(mx2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            wtb.i("Message list cannot be empty.");
            throw null;
        }
        lx2 lx2Var = mx2Var.g;
        Objects.requireNonNull(lx2Var);
        this.mConversationCallbackDelegate = lx2Var;
        this.mActions = dzd.a(mx2Var.h);
    }

    public static z88 validateSender(z88 z88Var) {
        Objects.requireNonNull(z88Var);
        Objects.requireNonNull(z88Var.a);
        Objects.requireNonNull(z88Var.d);
        return z88Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && lye.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public lx2 getConversationCallbackDelegate() {
        return this.mConversationCallbackDelegate;
    }

    public CarIcon getIcon() {
        return this.mIcon;
    }

    public String getId() {
        return this.mId;
    }

    public List<CarMessage> getMessages() {
        return this.mMessages;
    }

    public z88 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(lye.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        z88 z88Var = new z88();
        z88Var.a = "";
        z88Var.b = null;
        z88Var.c = null;
        z88Var.d = null;
        z88Var.e = false;
        z88Var.f = false;
        this.mSelf = z88Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new pmf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
