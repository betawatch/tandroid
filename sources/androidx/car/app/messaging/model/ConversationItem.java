package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class ConversationItem implements nx5 {
    private final List<Action> mActions;
    private final zy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final bc8 mSelf;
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
        List<CarMessage> a = k3e.a(az2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            knb.g("Message list cannot be empty.");
            throw null;
        }
        zy2 zy2Var = az2Var.g;
        Objects.requireNonNull(zy2Var);
        this.mConversationCallbackDelegate = zy2Var;
        this.mActions = k3e.a(az2Var.h);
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
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && j2f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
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

    public bc8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(j2f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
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
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new kqf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
