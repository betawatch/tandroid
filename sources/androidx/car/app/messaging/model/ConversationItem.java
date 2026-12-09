package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ConversationItem implements gz5 {
    private final List<Action> mActions;
    private final jz2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final ve8 mSelf;
    private final CarText mTitle;

    public ConversationItem(kz2 kz2Var) {
        String str = kz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = kz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(kz2Var.c);
        this.mIcon = kz2Var.d;
        this.mIsGroupConversation = kz2Var.e;
        List<CarMessage> a = x5e.a(kz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            bqb.d("Message list cannot be empty.");
            throw null;
        }
        jz2 jz2Var = kz2Var.g;
        Objects.requireNonNull(jz2Var);
        this.mConversationCallbackDelegate = jz2Var;
        this.mActions = x5e.a(kz2Var.h);
    }

    public static ve8 validateSender(ve8 ve8Var) {
        Objects.requireNonNull(ve8Var);
        Objects.requireNonNull(ve8Var.a);
        Objects.requireNonNull(ve8Var.d);
        return ve8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && d5f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public jz2 getConversationCallbackDelegate() {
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

    public ve8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(d5f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        ve8 ve8Var = new ve8();
        ve8Var.a = "";
        ve8Var.b = null;
        ve8Var.c = null;
        ve8Var.d = null;
        ve8Var.e = false;
        ve8Var.f = false;
        this.mSelf = ve8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new xsf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
