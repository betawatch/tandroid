package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ConversationItem implements q06 {
    private final List<Action> mActions;
    private final xy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final of8 mSelf;
    private final CarText mTitle;

    public ConversationItem(yy2 yy2Var) {
        String str = yy2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = yy2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(yy2Var.c);
        this.mIcon = yy2Var.d;
        this.mIsGroupConversation = yy2Var.e;
        List<CarMessage> a = jbh.a(yy2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            vce.b("Message list cannot be empty.");
            throw null;
        }
        xy2 xy2Var = yy2Var.g;
        Objects.requireNonNull(xy2Var);
        this.mConversationCallbackDelegate = xy2Var;
        this.mActions = jbh.a(yy2Var.h);
    }

    public static of8 validateSender(of8 of8Var) {
        Objects.requireNonNull(of8Var);
        Objects.requireNonNull(of8Var.a);
        Objects.requireNonNull(of8Var.d);
        return of8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && puh.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public xy2 getConversationCallbackDelegate() {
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

    public of8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(puh.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        of8 of8Var = new of8();
        of8Var.a = "";
        of8Var.b = null;
        of8Var.c = null;
        of8Var.d = null;
        of8Var.e = false;
        of8Var.f = false;
        this.mSelf = of8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new k4i((byte) 16));
        this.mActions = Collections.EMPTY_LIST;
    }
}
