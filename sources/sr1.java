// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sr1 implements ne9 {
    public final /* synthetic */ hw1 a;

    public sr1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
        ca7 messageObject;
        boolean z;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() == null || hw1Var.z() || hw1Var.X7() || hw1Var.isInPreviewMode() || hw1Var.b8()) {
            return;
        }
        if (view instanceof td2) {
            messageObject = ((td2) view).getPrimaryMessageObject();
        } else {
            if (!(view instanceof mm1)) {
                return;
            }
            messageObject = ((mm1) view).getMessageObject();
            if (messageObject.l0) {
                return;
            }
        }
        ca7 ca7Var = messageObject;
        if ((ca7Var.k instanceof TLRPC.TL_message_secret) || !ca7Var.z() || ca7Var.h3() || ca7Var.D == 27) {
            return;
        }
        TLRPC.Chat chat = hw1Var.e;
        if (chat == null || ve2.V(chat) || ve2.w(26, hw1Var.e)) {
            oc9.b(false);
            String S = hw1Var.getMediaDataController().S();
            if (S.startsWith("animated_")) {
                z = hw1Var.l6 >= 0;
                if (!z && (chatFull2 = hw1Var.s8) != null) {
                    z = ve2.w0(chatFull2, S);
                }
                if (z) {
                    hw1Var.xb(view, ca7Var, null, null, f, f2, sc9.b(S), true, false, false, false);
                    return;
                }
                return;
            }
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction == null || ca7Var.r4()) {
                return;
            }
            z = hw1Var.l6 >= 0;
            if (!z && (chatFull = hw1Var.s8) != null) {
                z = ve2.w0(chatFull, tL_availableReaction.reaction);
            }
            if (z) {
                hw1Var.xb(view, ca7Var, null, null, f, f2, sc9.c(tL_availableReaction), true, false, false, false);
            }
        }
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        td2 td2Var;
        ca7 messageObject;
        ca7 messageObject2;
        int i2;
        ewb ewbVar;
        hw1 hw1Var = this.a;
        z = ((e) hw1Var).inPreviewMode;
        if (z) {
            return;
        }
        hw1Var.R4 = true;
        boolean z2 = view instanceof mm1;
        if (z2 && (messageObject2 = ((mm1) view).getMessageObject()) != null) {
            TLRPC.MessageAction messageAction = messageObject2.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                if (tL_messageActionWalletTonConnectRequest.expires <= hw1Var.getConnectionsManager().getCurrentTime() || messageObject2.O3() || ca7.B0(messageObject2.k) != 777000) {
                    return;
                }
                Activity parentActivity = hw1Var.getParentActivity();
                i2 = ((e) hw1Var).currentAccount;
                long j = tL_messageActionWalletTonConnectRequest.session_id;
                int f1 = messageObject2.f1();
                ewbVar = ((e) hw1Var).resourceProvider;
                la5.q(parentActivity, i2, j, f1, ewbVar, null);
                return;
            }
        }
        boolean z3 = false;
        if (z2) {
            mm1 mm1Var = (mm1) view;
            if (mm1Var.getMessageObject().l0) {
                if (hw1Var.sb) {
                    return;
                }
                Bundle bundle = new Bundle();
                int i3 = mm1Var.getMessageObject().k.date;
                bundle.putLong("dialog_id", hw1Var.l6);
                bundle.putLong("topic_id", hw1Var.c());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                v91 v91Var = new v91(0, i3, bundle);
                v91Var.O = hw1Var;
                hw1Var.presentFragment(v91Var);
                return;
            }
            if (mm1Var.getMessageObject() != null && (mm1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                hw1Var.getNotificationCenter().k(ru7.q3, Long.valueOf(hw1Var.l6));
                return;
            }
        }
        if (z2) {
            mm1 mm1Var2 = (mm1) view;
            if (mm1Var2.getMessageObject() != null && (mm1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                am.g3(new ae(this, mm1Var2.getMessageObject().O1(), (byte) 15), 16L);
                return;
            }
        }
        aVar = ((e) hw1Var).actionBar;
        if (aVar.C() || hw1Var.c8()) {
            if (view instanceof td2) {
                wu1 wu1Var = hw1Var.w9;
                td2 td2Var2 = (td2) view;
                if (wu1Var.y(td2Var2.getMessageObject())) {
                    return;
                } else {
                    z3 = !td2Var2.F2(f);
                }
            }
            hw1Var.Sa(view, f, f2, z3);
            return;
        }
        if (!(view instanceof td2) || (messageObject = (td2Var = (td2) view).getMessageObject()) == null || messageObject.D != 27) {
            hw1Var.Z5(view, true, false, f, f2, true, false, false);
            return;
        }
        messageObject.a6();
        messageObject.M1 = true;
        td2Var.L1();
        view.requestLayout();
        if (i >= 0) {
            hw1Var.D0.g(i);
        }
    }

    @Override // ne9
    public final boolean o0(View view) {
        boolean z;
        ca7 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        hw1 hw1Var = this.a;
        if (!hw1Var.b8() && (!((z = view instanceof td2)) || !((td2) view).U2())) {
            String S = hw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                boolean z2 = hw1Var.l6 >= 0;
                if (!z2 && (chatFull = hw1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = ve2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((td2) view).getPrimaryMessageObject();
                    } else if (view instanceof mm1) {
                        messageObject = ((mm1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.o4() && messageObject.z() && !messageObject.Z2()) {
                        aVar = ((e) hw1Var).actionBar;
                        if (!aVar.C() && !hw1Var.z() && !hw1Var.X7() && !messageObject.r4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
