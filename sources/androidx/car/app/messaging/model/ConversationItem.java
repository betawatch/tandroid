package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ConversationItem implements f06 {
    private final List<Action> mActions;
    private final tz2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final uf8 mSelf;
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
        List<CarMessage> a = z7e.a(uz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            vrb.b("Message list cannot be empty.");
            throw null;
        }
        tz2 tz2Var = uz2Var.g;
        Objects.requireNonNull(tz2Var);
        this.mConversationCallbackDelegate = tz2Var;
        this.mActions = z7e.a(uz2Var.h);
    }

    public static uf8 validateSender(uf8 uf8Var) {
        Objects.requireNonNull(uf8Var);
        Objects.requireNonNull(uf8Var.a);
        Objects.requireNonNull(uf8Var.d);
        return uf8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && e7f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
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

    public uf8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(e7f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        uf8 uf8Var = new uf8();
        uf8Var.a = "";
        uf8Var.b = null;
        uf8Var.c = null;
        uf8Var.d = null;
        uf8Var.e = false;
        uf8Var.f = false;
        this.mSelf = uf8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new wuf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
