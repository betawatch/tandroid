package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ConversationItem implements n66 {
    private final List<Action> mActions;
    private final y13 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final wm8 mSelf;
    private final CarText mTitle;

    public ConversationItem(z13 z13Var) {
        String str = z13Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = z13Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(z13Var.c);
        this.mIcon = z13Var.d;
        this.mIsGroupConversation = z13Var.e;
        List<CarMessage> a = lle.a(z13Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            qac.g("Message list cannot be empty.");
            throw null;
        }
        y13 y13Var = z13Var.g;
        Objects.requireNonNull(y13Var);
        this.mConversationCallbackDelegate = y13Var;
        this.mActions = lle.a(z13Var.h);
    }

    public static wm8 validateSender(wm8 wm8Var) {
        Objects.requireNonNull(wm8Var);
        Objects.requireNonNull(wm8Var.a);
        Objects.requireNonNull(wm8Var.d);
        return wm8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && ajf.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public y13 getConversationCallbackDelegate() {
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

    public wm8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(ajf.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        wm8 wm8Var = new wm8();
        wm8Var.a = "";
        wm8Var.b = null;
        wm8Var.c = null;
        wm8Var.d = null;
        wm8Var.e = false;
        wm8Var.f = false;
        this.mSelf = wm8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new jxe());
        this.mActions = Collections.EMPTY_LIST;
    }
}
