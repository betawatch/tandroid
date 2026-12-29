package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ConversationItem implements r06 {
    private final List<Action> mActions;
    private final zy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final gh8 mSelf;
    private final CarText mTitle;

    public ConversationItem(az2 az2Var) {
        String str = az2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = az2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(az2Var.c);
        this.mIcon = az2Var.d;
        this.mIsGroupConversation = az2Var.e;
        List<CarMessage> a = yeh.a(az2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            rfe.b("Message list cannot be empty.");
            throw null;
        }
        zy2 zy2Var = az2Var.g;
        Objects.requireNonNull(zy2Var);
        this.mConversationCallbackDelegate = zy2Var;
        this.mActions = yeh.a(az2Var.h);
    }

    public static gh8 validateSender(gh8 gh8Var) {
        Objects.requireNonNull(gh8Var);
        Objects.requireNonNull(gh8Var.a);
        Objects.requireNonNull(gh8Var.d);
        return gh8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && hyh.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public zy2 getConversationCallbackDelegate() {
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

    public gh8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(hyh.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        gh8 gh8Var = new gh8();
        gh8Var.a = "";
        gh8Var.b = null;
        gh8Var.c = null;
        gh8Var.d = null;
        gh8Var.e = false;
        gh8Var.f = false;
        this.mSelf = gh8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new d8i((byte) 16));
        this.mActions = Collections.EMPTY_LIST;
    }
}
