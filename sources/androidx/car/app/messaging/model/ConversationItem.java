package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ConversationItem implements i66 {
    private final List<Action> mActions;
    private final s13 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final sn8 mSelf;
    private final CarText mTitle;

    public ConversationItem(t13 t13Var) {
        String str = t13Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = t13Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(t13Var.c);
        this.mIcon = t13Var.d;
        this.mIsGroupConversation = t13Var.e;
        List<CarMessage> a = a6g.a(t13Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            dld.b("Message list cannot be empty.");
            throw null;
        }
        s13 s13Var = t13Var.g;
        Objects.requireNonNull(s13Var);
        this.mConversationCallbackDelegate = s13Var;
        this.mActions = a6g.a(t13Var.h);
    }

    public static sn8 validateSender(sn8 sn8Var) {
        Objects.requireNonNull(sn8Var);
        Objects.requireNonNull(sn8Var.a);
        Objects.requireNonNull(sn8Var.d);
        return sn8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && p3h.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public s13 getConversationCallbackDelegate() {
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

    public sn8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(p3h.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        sn8 sn8Var = new sn8();
        sn8Var.a = "";
        sn8Var.b = null;
        sn8Var.c = null;
        sn8Var.d = null;
        sn8Var.e = false;
        sn8Var.f = false;
        this.mSelf = sn8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new yhg());
        this.mActions = Collections.EMPTY_LIST;
    }
}
