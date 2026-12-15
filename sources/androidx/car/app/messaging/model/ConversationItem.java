package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ConversationItem implements c06 {
    private final List<Action> mActions;
    private final tz2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final rf8 mSelf;
    private final CarText mTitle;

    public ConversationItem(uz2 uz2Var) {
        String str = uz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = uz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(uz2Var.c);
        this.mIcon = uz2Var.d;
        this.mIsGroupConversation = uz2Var.e;
        List<CarMessage> a = v7e.a(uz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            prb.b("Message list cannot be empty.");
            throw null;
        }
        tz2 tz2Var = uz2Var.g;
        Objects.requireNonNull(tz2Var);
        this.mConversationCallbackDelegate = tz2Var;
        this.mActions = v7e.a(uz2Var.h);
    }

    public static rf8 validateSender(rf8 rf8Var) {
        Objects.requireNonNull(rf8Var);
        Objects.requireNonNull(rf8Var.a);
        Objects.requireNonNull(rf8Var.d);
        return rf8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && a7f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public tz2 getConversationCallbackDelegate() {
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

    public rf8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(a7f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        rf8 rf8Var = new rf8();
        rf8Var.a = "";
        rf8Var.b = null;
        rf8Var.c = null;
        rf8Var.d = null;
        rf8Var.e = false;
        rf8Var.f = false;
        this.mSelf = rf8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new suf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
