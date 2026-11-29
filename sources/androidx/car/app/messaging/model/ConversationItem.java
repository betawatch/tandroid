package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ConversationItem implements mv5 {
    private final List<Action> mActions;
    private final iy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final k98 mSelf;
    private final CarText mTitle;

    public ConversationItem(jy2 jy2Var) {
        String str = jy2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = jy2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(jy2Var.c);
        this.mIcon = jy2Var.d;
        this.mIsGroupConversation = jy2Var.e;
        List<CarMessage> a = rzd.a(jy2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            okb.g("Message list cannot be empty.");
            throw null;
        }
        iy2 iy2Var = jy2Var.g;
        Objects.requireNonNull(iy2Var);
        this.mConversationCallbackDelegate = iy2Var;
        this.mActions = rzd.a(jy2Var.h);
    }

    public static k98 validateSender(k98 k98Var) {
        Objects.requireNonNull(k98Var);
        Objects.requireNonNull(k98Var.a);
        Objects.requireNonNull(k98Var.d);
        return k98Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && xye.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public iy2 getConversationCallbackDelegate() {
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

    public k98 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(xye.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        k98 k98Var = new k98();
        k98Var.a = "";
        k98Var.b = null;
        k98Var.c = null;
        k98Var.d = null;
        k98Var.e = false;
        k98Var.f = false;
        this.mSelf = k98Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new bnf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
