package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ConversationItem implements ox5 {
    private final List<Action> mActions;
    private final az2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final bc8 mSelf;
    private final CarText mTitle;

    public ConversationItem(bz2 bz2Var) {
        String str = bz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = bz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(bz2Var.c);
        this.mIcon = bz2Var.d;
        this.mIsGroupConversation = bz2Var.e;
        List<CarMessage> a = j3e.a(bz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            knb.g("Message list cannot be empty.");
            throw null;
        }
        az2 az2Var = bz2Var.g;
        Objects.requireNonNull(az2Var);
        this.mConversationCallbackDelegate = az2Var;
        this.mActions = j3e.a(bz2Var.h);
    }

    public static bc8 validateSender(bc8 bc8Var) {
        Objects.requireNonNull(bc8Var);
        Objects.requireNonNull(bc8Var.a);
        Objects.requireNonNull(bc8Var.d);
        return bc8Var;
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

    public az2 getConversationCallbackDelegate() {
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

    public bc8 getSelf() {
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
        bc8 bc8Var = new bc8();
        bc8Var.a = "";
        bc8Var.b = null;
        bc8Var.c = null;
        bc8Var.d = null;
        bc8Var.e = false;
        bc8Var.f = false;
        this.mSelf = bc8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new jqf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
