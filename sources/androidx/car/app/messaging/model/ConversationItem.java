package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ConversationItem implements by5 {
    private final List<Action> mActions;
    private final ez2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final qd8 mSelf;
    private final CarText mTitle;

    public ConversationItem(fz2 fz2Var) {
        String str = fz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = fz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(fz2Var.c);
        this.mIcon = fz2Var.d;
        this.mIsGroupConversation = fz2Var.e;
        List<CarMessage> a = e5e.a(fz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            fpb.c("Message list cannot be empty.");
            throw null;
        }
        ez2 ez2Var = fz2Var.g;
        Objects.requireNonNull(ez2Var);
        this.mConversationCallbackDelegate = ez2Var;
        this.mActions = e5e.a(fz2Var.h);
    }

    public static qd8 validateSender(qd8 qd8Var) {
        Objects.requireNonNull(qd8Var);
        Objects.requireNonNull(qd8Var.a);
        Objects.requireNonNull(qd8Var.d);
        return qd8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && i4f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public ez2 getConversationCallbackDelegate() {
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

    public qd8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(i4f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        qd8 qd8Var = new qd8();
        qd8Var.a = "";
        qd8Var.b = null;
        qd8Var.c = null;
        qd8Var.d = null;
        qd8Var.e = false;
        qd8Var.f = false;
        this.mSelf = qd8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new esf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
