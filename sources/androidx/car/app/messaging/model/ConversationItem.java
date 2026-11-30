package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ConversationItem implements uv5 {
    private final List<Action> mActions;
    private final nx2 mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final ga8 mSelf;
    private final CarText mTitle;

    public ConversationItem(ox2 ox2Var) {
        String str = ox2Var.a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = ox2Var.b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(ox2Var.c);
        this.mIcon = ox2Var.d;
        this.mIsGroupConversation = ox2Var.e;
        List<CarMessage> a = c1e.a(ox2Var.f);
        Objects.requireNonNull(a);
        List<CarMessage> list = a;
        this.mMessages = list;
        if (list.isEmpty()) {
            llb.g("Message list cannot be empty.");
            throw null;
        }
        nx2 nx2Var = ox2Var.g;
        Objects.requireNonNull(nx2Var);
        this.mConversationCallbackDelegate = nx2Var;
        this.mActions = c1e.a(ox2Var.h);
    }

    public static ga8 validateSender(ga8 ga8Var) {
        Objects.requireNonNull(ga8Var);
        Objects.requireNonNull(ga8Var.a);
        Objects.requireNonNull(ga8Var.d);
        return ga8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && h0f.a(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public nx2 getConversationCallbackDelegate() {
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

    public ga8 getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(h0f.b(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        ga8 ga8Var = new ga8();
        ga8Var.a = "";
        ga8Var.b = null;
        ga8Var.c = null;
        ga8Var.d = null;
        ga8Var.e = false;
        ga8Var.f = false;
        this.mSelf = ga8Var;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new hof((byte) 15));
        this.mActions = Collections.EMPTY_LIST;
    }
}
