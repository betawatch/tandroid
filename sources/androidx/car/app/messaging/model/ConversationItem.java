package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ConversationItem implements tw5 {
    private final List<Action> mActions;
    private final gy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final kb8 mSelf;
    private final CarText mTitle;

    public ConversationItem(hy2 hy2Var) {
        String str = hy2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = hy2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(hy2Var.c);
        this.mIcon = hy2Var.d;
        this.mIsGroupConversation = hy2Var.e;
        List<CarMessage> a = j2e.a(hy2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            qmb.g("Message list cannot be empty.");
            throw null;
        }
        gy2 gy2Var = hy2Var.g;
        Objects.requireNonNull(gy2Var);
        this.mConversationCallbackDelegate = gy2Var;
        this.mActions = j2e.a(hy2Var.h);
    }

    public static kb8 validateSender(kb8 kb8Var) {
        Objects.requireNonNull(kb8Var);
        Objects.requireNonNull(kb8Var.a);
        Objects.requireNonNull(kb8Var.d);
        return kb8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && k1f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public gy2 getConversationCallbackDelegate() {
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

    public kb8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(k1f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        kb8 kb8Var = new kb8();
        kb8Var.a = "";
        kb8Var.b = null;
        kb8Var.c = null;
        kb8Var.d = null;
        kb8Var.e = false;
        kb8Var.f = false;
        this.mSelf = kb8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new jpf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
