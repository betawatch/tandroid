package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class ConversationItem implements sw5 {
    private final List<Action> mActions;
    private final gy2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final lb8 mSelf;
    private final CarText mTitle;

    public ConversationItem(hy2 hy2Var) {
        String str = hy2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = hy2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(hy2Var.c);
        this.mIcon = hy2Var.d;
        this.mIsGroupConversation = hy2Var.e;
        List<CarMessage> a = k2e.a(hy2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            rmb.g("Message list cannot be empty.");
            throw null;
        }
        gy2 gy2Var = hy2Var.g;
        Objects.requireNonNull(gy2Var);
        this.mConversationCallbackDelegate = gy2Var;
        this.mActions = k2e.a(hy2Var.h);
    }

    public static lb8 validateSender(lb8 lb8Var) {
        Objects.requireNonNull(lb8Var);
        Objects.requireNonNull(lb8Var.a);
        Objects.requireNonNull(lb8Var.d);
        return lb8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && l1f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public gy2 getConversationCallbackDelegate() {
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

    public lb8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(l1f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        lb8 lb8Var = new lb8();
        lb8Var.a = "";
        lb8Var.b = null;
        lb8Var.c = null;
        lb8Var.d = null;
        lb8Var.e = false;
        lb8Var.f = false;
        this.mSelf = lb8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new kpf((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
