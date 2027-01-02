package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ConversationItem implements dv5 {
    private final List<Action> mActions;
    private final lw2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final t98 mSelf;
    private final CarText mTitle;

    public ConversationItem(mw2 mw2Var) {
        String str = mw2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = mw2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(mw2Var.c);
        this.mIcon = mw2Var.d;
        this.mIsGroupConversation = mw2Var.e;
        List<CarMessage> a = onh.a(mw2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            fce.b("Message list cannot be empty.");
            throw null;
        }
        lw2 lw2Var = mw2Var.g;
        Objects.requireNonNull(lw2Var);
        this.mConversationCallbackDelegate = lw2Var;
        this.mActions = onh.a(mw2Var.h);
    }

    public static t98 validateSender(t98 t98Var) {
        Objects.requireNonNull(t98Var);
        Objects.requireNonNull(t98Var.a);
        Objects.requireNonNull(t98Var.d);
        return t98Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && t6i.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public lw2 getConversationCallbackDelegate() {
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

    public t98 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(t6i.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        t98 t98Var = new t98();
        t98Var.a = "";
        t98Var.b = null;
        t98Var.c = null;
        t98Var.d = null;
        t98Var.e = false;
        t98Var.f = false;
        this.mSelf = t98Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new kfi());
        this.mActions = Collections.EMPTY_LIST;
    }
}
