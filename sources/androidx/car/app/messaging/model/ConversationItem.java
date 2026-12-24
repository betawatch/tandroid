package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ConversationItem implements q06 {
    private final List<Action> mActions;
    private final qz2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final ih8 mSelf;
    private final CarText mTitle;

    public ConversationItem(rz2 rz2Var) {
        String str = rz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = rz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(rz2Var.c);
        this.mIcon = rz2Var.d;
        this.mIsGroupConversation = rz2Var.e;
        List<CarMessage> a = zae.a(rz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            cub.b("Message list cannot be empty.");
            throw null;
        }
        qz2 qz2Var = rz2Var.g;
        Objects.requireNonNull(qz2Var);
        this.mConversationCallbackDelegate = qz2Var;
        this.mActions = zae.a(rz2Var.h);
    }

    public static ih8 validateSender(ih8 ih8Var) {
        Objects.requireNonNull(ih8Var);
        Objects.requireNonNull(ih8Var.a);
        Objects.requireNonNull(ih8Var.d);
        return ih8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && iaf.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public qz2 getConversationCallbackDelegate() {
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

    public ih8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(iaf.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        ih8 ih8Var = new ih8();
        ih8Var.a = "";
        ih8Var.b = null;
        ih8Var.c = null;
        ih8Var.d = null;
        ih8Var.e = false;
        ih8Var.f = false;
        this.mSelf = ih8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new eyf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
