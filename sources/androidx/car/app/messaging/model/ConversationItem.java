package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ConversationItem implements i56 {
    private final List<Action> mActions;
    private final y03 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final km8 mSelf;
    private final CarText mTitle;

    public ConversationItem(z03 z03Var) {
        String str = z03Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = z03Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(z03Var.c);
        this.mIcon = z03Var.d;
        this.mIsGroupConversation = z03Var.e;
        List<CarMessage> a = yje.a(z03Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            wzb.b("Message list cannot be empty.");
            throw null;
        }
        y03 y03Var = z03Var.g;
        Objects.requireNonNull(y03Var);
        this.mConversationCallbackDelegate = y03Var;
        this.mActions = yje.a(z03Var.h);
    }

    public static km8 validateSender(km8 km8Var) {
        Objects.requireNonNull(km8Var);
        Objects.requireNonNull(km8Var.a);
        Objects.requireNonNull(km8Var.d);
        return km8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && vhf.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public y03 getConversationCallbackDelegate() {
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

    public km8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(vhf.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        km8 km8Var = new km8();
        km8Var.a = "";
        km8Var.b = null;
        km8Var.c = null;
        km8Var.d = null;
        km8Var.e = false;
        km8Var.f = false;
        this.mSelf = km8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new ewe());
        this.mActions = Collections.EMPTY_LIST;
    }
}
