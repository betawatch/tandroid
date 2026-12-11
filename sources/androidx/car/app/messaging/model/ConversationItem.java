package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ConversationItem implements ez5 {
    private final List<Action> mActions;
    private final gz2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final me8 mSelf;
    private final CarText mTitle;

    public ConversationItem(hz2 hz2Var) {
        String str = hz2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = hz2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(hz2Var.c);
        this.mIcon = hz2Var.d;
        this.mIsGroupConversation = hz2Var.e;
        List<CarMessage> a = q5e.a(hz2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            xpb.d("Message list cannot be empty.");
            throw null;
        }
        gz2 gz2Var = hz2Var.g;
        Objects.requireNonNull(gz2Var);
        this.mConversationCallbackDelegate = gz2Var;
        this.mActions = q5e.a(hz2Var.h);
    }

    public static me8 validateSender(me8 me8Var) {
        Objects.requireNonNull(me8Var);
        Objects.requireNonNull(me8Var.a);
        Objects.requireNonNull(me8Var.d);
        return me8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && u4f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public gz2 getConversationCallbackDelegate() {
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

    public me8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(u4f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        me8 me8Var = new me8();
        me8Var.a = "";
        me8Var.b = null;
        me8Var.c = null;
        me8Var.d = null;
        me8Var.e = false;
        me8Var.f = false;
        this.mSelf = me8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new psf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
