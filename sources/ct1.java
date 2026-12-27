// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ct1 implements en9 {
    public final /* synthetic */ qx1 a;

    public ct1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        vf2 vf2Var;
        hh7 messageObject;
        hh7 messageObject2;
        int i2;
        bqd bqdVar;
        qx1 qx1Var = this.a;
        z = ((e) qx1Var).inPreviewMode;
        if (z) {
            return;
        }
        qx1Var.W4 = true;
        boolean z2 = view instanceof yn1;
        if (z2 && (messageObject2 = ((yn1) view).getMessageObject()) != null) {
            TLRPC.MessageAction messageAction = messageObject2.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                if (tL_messageActionWalletTonConnectRequest.expires <= qx1Var.getConnectionsManager().getCurrentTime() || messageObject2.Z3() || hh7.E0(messageObject2.k) != 777000) {
                    return;
                }
                Activity parentActivity = qx1Var.getParentActivity();
                i2 = ((e) qx1Var).currentAccount;
                long j = tL_messageActionWalletTonConnectRequest.session_id;
                int i1 = messageObject2.i1();
                bqdVar = ((e) qx1Var).resourceProvider;
                ug5.q(parentActivity, i2, j, i1, bqdVar, null);
                return;
            }
        }
        boolean z3 = false;
        if (z2) {
            yn1 yn1Var = (yn1) view;
            if (yn1Var.getMessageObject().l0) {
                if (qx1Var.yb) {
                    return;
                }
                Bundle bundle = new Bundle();
                int i3 = yn1Var.getMessageObject().k.date;
                bundle.putLong("dialog_id", qx1Var.q6);
                bundle.putLong("topic_id", qx1Var.c());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                hb1 hb1Var = new hb1(0, i3, bundle);
                hb1Var.R = qx1Var;
                qx1Var.presentFragment(hb1Var);
                return;
            }
            if (yn1Var.getMessageObject() != null && (yn1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                qx1Var.getNotificationCenter().k(q28.t3, Long.valueOf(qx1Var.q6));
                return;
            }
        }
        if (z2) {
            yn1 yn1Var2 = (yn1) view;
            if (yn1Var2.getMessageObject() != null && (yn1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                an.i3(new bf(this, yn1Var2.getMessageObject().R1(), (byte) 17), 16L);
                return;
            }
        }
        aVar = ((e) qx1Var).actionBar;
        if (aVar.D() || qx1Var.m8()) {
            if (view instanceof vf2) {
                ew1 ew1Var = qx1Var.D9;
                vf2 vf2Var2 = (vf2) view;
                if (ew1Var.y(vf2Var2.getMessageObject())) {
                    return;
                } else {
                    z3 = !vf2Var2.O2(f);
                }
            }
            qx1Var.cb(view, f, f2, z3);
            return;
        }
        if (!(view instanceof vf2) || (messageObject = (vf2Var = (vf2) view).getMessageObject()) == null || messageObject.D != 27) {
            qx1Var.f6(view, true, false, f, f2, true, false, false);
            return;
        }
        messageObject.m6();
        messageObject.M1 = true;
        vf2Var.N1();
        view.requestLayout();
        if (i >= 0) {
            qx1Var.H0.g(i);
        }
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
        hh7 messageObject;
        boolean z;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        qx1 qx1Var = this.a;
        if (qx1Var.getParentActivity() == null || qx1Var.B() || qx1Var.f8() || qx1Var.isInPreviewMode() || qx1Var.l8()) {
            return;
        }
        if (view instanceof vf2) {
            messageObject = ((vf2) view).getPrimaryMessageObject();
        } else {
            if (!(view instanceof yn1)) {
                return;
            }
            messageObject = ((yn1) view).getMessageObject();
            if (messageObject.l0) {
                return;
            }
        }
        hh7 hh7Var = messageObject;
        if ((hh7Var.k instanceof TLRPC.TL_message_secret) || !hh7Var.z() || hh7Var.s3() || hh7Var.D == 27) {
            return;
        }
        TLRPC.Chat chat = qx1Var.e;
        if (chat == null || xg2.V(chat) || xg2.w(26, qx1Var.e)) {
            gl9.b(false);
            String T = qx1Var.getMediaDataController().T();
            if (T.startsWith("animated_")) {
                z = qx1Var.q6 >= 0;
                if (!z && (chatFull2 = qx1Var.y8) != null) {
                    z = xg2.w0(chatFull2, T);
                }
                if (z) {
                    qx1Var.Hb(view, hh7Var, null, null, f, f2, kl9.b(T), true, false, false, false);
                    return;
                }
                return;
            }
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qx1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction == null || hh7Var.C4()) {
                return;
            }
            z = qx1Var.q6 >= 0;
            if (!z && (chatFull = qx1Var.y8) != null) {
                z = xg2.w0(chatFull, tL_availableReaction.reaction);
            }
            if (z) {
                qx1Var.Hb(view, hh7Var, null, null, f, f2, kl9.c(tL_availableReaction), true, false, false, false);
            }
        }
    }

    @Override // en9
    public final boolean u(View view) {
        hh7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        qx1 qx1Var = this.a;
        if (!qx1Var.l8() && (!(view instanceof vf2) || !((vf2) view).d3())) {
            String T = qx1Var.getMediaDataController().T();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qx1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction != null || (T != null && T.startsWith("animated_"))) {
                boolean z = qx1Var.q6 >= 0;
                if (!z && (chatFull = qx1Var.y8) != null) {
                    if (tL_availableReaction != null) {
                        T = tL_availableReaction.reaction;
                    }
                    z = xg2.w0(chatFull, T);
                }
                if (z && (b = p2g.b(view)) != null && !b.l0 && !b.z4() && b.z() && !b.k3()) {
                    aVar = ((e) qx1Var).actionBar;
                    if (!aVar.D() && !qx1Var.B() && !qx1Var.f8() && !b.C4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
