package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ConversationItem implements g66 {
    private final List<Action> mActions;
    private final r13 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final sm8 mSelf;
    private final CarText mTitle;

    public ConversationItem(s13 s13Var) {
        String str = s13Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = s13Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(s13Var.c);
        this.mIcon = s13Var.d;
        this.mIsGroupConversation = s13Var.e;
        List<CarMessage> a = s4g.a(s13Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            ujd.b("Message list cannot be empty.");
            throw null;
        }
        r13 r13Var = s13Var.g;
        Objects.requireNonNull(r13Var);
        this.mConversationCallbackDelegate = r13Var;
        this.mActions = s4g.a(s13Var.h);
    }

    public static sm8 validateSender(sm8 sm8Var) {
        Objects.requireNonNull(sm8Var);
        Objects.requireNonNull(sm8Var.a);
        Objects.requireNonNull(sm8Var.d);
        return sm8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && m2h.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public r13 getConversationCallbackDelegate() {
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

    public sm8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(m2h.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        sm8 sm8Var = new sm8();
        sm8Var.a = "";
        sm8Var.b = null;
        sm8Var.c = null;
        sm8Var.d = null;
        sm8Var.e = false;
        sm8Var.f = false;
        this.mSelf = sm8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new jgg());
        this.mActions = Collections.EMPTY_LIST;
    }
}
