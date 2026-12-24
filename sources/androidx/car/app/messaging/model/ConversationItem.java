package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ConversationItem implements q66 {
    private final List<Action> mActions;
    private final a23 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final wn8 mSelf;
    private final CarText mTitle;

    public ConversationItem(b23 b23Var) {
        String str = b23Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = b23Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(b23Var.c);
        this.mIcon = b23Var.d;
        this.mIsGroupConversation = b23Var.e;
        List<CarMessage> a = ome.a(b23Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            w5c.h("Message list cannot be empty.");
            throw null;
        }
        a23 a23Var = b23Var.g;
        Objects.requireNonNull(a23Var);
        this.mConversationCallbackDelegate = a23Var;
        this.mActions = ome.a(b23Var.h);
    }

    public static wn8 validateSender(wn8 wn8Var) {
        Objects.requireNonNull(wn8Var);
        Objects.requireNonNull(wn8Var.a);
        Objects.requireNonNull(wn8Var.d);
        return wn8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && ikf.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public a23 getConversationCallbackDelegate() {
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

    public wn8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(ikf.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        wn8 wn8Var = new wn8();
        wn8Var.a = "";
        wn8Var.b = null;
        wn8Var.c = null;
        wn8Var.d = null;
        wn8Var.e = false;
        wn8Var.f = false;
        this.mSelf = wn8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new sye());
        this.mActions = Collections.EMPTY_LIST;
    }
}
