package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ConversationItem implements d06 {
    private final List<Action> mActions;
    private final tz2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final sf8 mSelf;
    private final CarText mTitle;

    public ConversationItem(uz2 uz2Var) {
        String str = uz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = uz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(uz2Var.c);
        this.mIcon = uz2Var.d;
        this.mIsGroupConversation = uz2Var.e;
        List<CarMessage> a = x7e.a(uz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            trb.b("Message list cannot be empty.");
            throw null;
        }
        tz2 tz2Var = uz2Var.g;
        Objects.requireNonNull(tz2Var);
        this.mConversationCallbackDelegate = tz2Var;
        this.mActions = x7e.a(uz2Var.h);
    }

    public static sf8 validateSender(sf8 sf8Var) {
        Objects.requireNonNull(sf8Var);
        Objects.requireNonNull(sf8Var.a);
        Objects.requireNonNull(sf8Var.d);
        return sf8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && c7f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public tz2 getConversationCallbackDelegate() {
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

    public sf8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(c7f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        sf8 sf8Var = new sf8();
        sf8Var.a = "";
        sf8Var.b = null;
        sf8Var.c = null;
        sf8Var.d = null;
        sf8Var.e = false;
        sf8Var.f = false;
        this.mSelf = sf8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new uuf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
