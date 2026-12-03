package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ConversationItem implements mx5 {
    private final List<Action> mActions;
    private final zy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final ac8 mSelf;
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
        List<CarMessage> a = j3e.a(az2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            jnb.g("Message list cannot be empty.");
            throw null;
        }
        zy2 zy2Var = az2Var.g;
        Objects.requireNonNull(zy2Var);
        this.mConversationCallbackDelegate = zy2Var;
        this.mActions = j3e.a(az2Var.h);
    }

    public static ac8 validateSender(ac8 ac8Var) {
        Objects.requireNonNull(ac8Var);
        Objects.requireNonNull(ac8Var.a);
        Objects.requireNonNull(ac8Var.d);
        return ac8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && i2f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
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

    public ac8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(i2f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        ac8 ac8Var = new ac8();
        ac8Var.a = "";
        ac8Var.b = null;
        ac8Var.c = null;
        ac8Var.d = null;
        ac8Var.e = false;
        ac8Var.f = false;
        this.mSelf = ac8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new jqf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
