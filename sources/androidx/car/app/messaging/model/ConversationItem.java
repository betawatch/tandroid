package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ConversationItem implements fx5 {
    private final List<Action> mActions;
    private final kx2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final kc8 mSelf;
    private final CarText mTitle;

    public ConversationItem(lx2 lx2Var) {
        String str = lx2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = lx2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(lx2Var.c);
        this.mIcon = lx2Var.d;
        this.mIsGroupConversation = lx2Var.e;
        List<CarMessage> a = pnh.a(lx2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            une.b("Message list cannot be empty.");
            throw null;
        }
        kx2 kx2Var = lx2Var.g;
        Objects.requireNonNull(kx2Var);
        this.mConversationCallbackDelegate = kx2Var;
        this.mActions = pnh.a(lx2Var.h);
    }

    public static kc8 validateSender(kc8 kc8Var) {
        Objects.requireNonNull(kc8Var);
        Objects.requireNonNull(kc8Var.a);
        Objects.requireNonNull(kc8Var.d);
        return kc8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && o6i.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public kx2 getConversationCallbackDelegate() {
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

    public kc8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(o6i.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        kc8 kc8Var = new kc8();
        kc8Var.a = "";
        kc8Var.b = null;
        kc8Var.c = null;
        kc8Var.d = null;
        kc8Var.e = false;
        kc8Var.f = false;
        this.mSelf = kc8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new rfi());
        this.mActions = Collections.EMPTY_LIST;
    }
}
