// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jt1 implements jo9 {
    public final /* synthetic */ yx1 a;

    public jt1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        fi7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        yx1 yx1Var = this.a;
        if (!yx1Var.h8() && (!(view instanceof eg2) || !((eg2) view).c3())) {
            String T = yx1Var.getMediaDataController().T();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yx1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction != null || (T != null && T.startsWith("animated_"))) {
                boolean z = yx1Var.p6 >= 0;
                if (!z && (chatFull = yx1Var.x8) != null) {
                    if (tL_availableReaction != null) {
                        T = tL_availableReaction.reaction;
                    }
                    z = hh2.w0(chatFull, T);
                }
                if (z && (b = rke.b(view)) != null && !b.l0 && !b.z4() && b.z() && !b.k3()) {
                    aVar = ((e) yx1Var).actionBar;
                    if (!aVar.D() && !yx1Var.B() && !yx1Var.b8() && !b.C4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        eg2 eg2Var;
        fi7 messageObject;
        fi7 messageObject2;
        int i2;
        h8c h8cVar;
        yx1 yx1Var = this.a;
        z = ((e) yx1Var).inPreviewMode;
        if (z) {
            return;
        }
        yx1Var.V4 = true;
        boolean z2 = view instanceof fo1;
        if (z2 && (messageObject2 = ((fo1) view).getMessageObject()) != null) {
            TLRPC.MessageAction messageAction = messageObject2.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                if (tL_messageActionWalletTonConnectRequest.expires <= yx1Var.getConnectionsManager().getCurrentTime() || messageObject2.Z3() || fi7.E0(messageObject2.k) != 777000) {
                    return;
                }
                Activity parentActivity = yx1Var.getParentActivity();
                i2 = ((e) yx1Var).currentAccount;
                long j = tL_messageActionWalletTonConnectRequest.session_id;
                int i1 = messageObject2.i1();
                h8cVar = ((e) yx1Var).resourceProvider;
                fh5.q(parentActivity, i2, j, i1, h8cVar, null);
                return;
            }
        }
        boolean z3 = false;
        if (z2) {
            fo1 fo1Var = (fo1) view;
            if (fo1Var.getMessageObject().l0) {
                if (yx1Var.xb) {
                    return;
                }
                Bundle bundle = new Bundle();
                int i3 = fo1Var.getMessageObject().k.date;
                bundle.putLong("dialog_id", yx1Var.p6);
                bundle.putLong("topic_id", yx1Var.c());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                ob1 ob1Var = new ob1(0, i3, bundle);
                ob1Var.R = yx1Var;
                yx1Var.presentFragment(ob1Var);
                return;
            }
            if (fo1Var.getMessageObject() != null && (fo1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                yx1Var.getNotificationCenter().k(j38.t3, Long.valueOf(yx1Var.p6));
                return;
            }
        }
        if (z2) {
            fo1 fo1Var2 = (fo1) view;
            if (fo1Var2.getMessageObject() != null && (fo1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                cn.h3(new cf(this, fo1Var2.getMessageObject().R1(), (byte) 17), 16L);
                return;
            }
        }
        aVar = ((e) yx1Var).actionBar;
        if (aVar.D() || yx1Var.i8()) {
            if (view instanceof eg2) {
                mw1 mw1Var = yx1Var.C9;
                eg2 eg2Var2 = (eg2) view;
                if (mw1Var.y(eg2Var2.getMessageObject())) {
                    return;
                } else {
                    z3 = !eg2Var2.N2(f);
                }
            }
            yx1Var.Ya(view, f, f2, z3);
            return;
        }
        if (!(view instanceof eg2) || (messageObject = (eg2Var = (eg2) view).getMessageObject()) == null || messageObject.D != 27) {
            yx1Var.e6(view, true, false, f, f2, true, false, false);
            return;
        }
        messageObject.m6();
        messageObject.M1 = true;
        eg2Var.M1();
        view.requestLayout();
        if (i >= 0) {
            yx1Var.H0.g(i);
        }
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
        fi7 messageObject;
        boolean z;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() == null || yx1Var.B() || yx1Var.b8() || yx1Var.isInPreviewMode() || yx1Var.h8()) {
            return;
        }
        if (view instanceof eg2) {
            messageObject = ((eg2) view).getPrimaryMessageObject();
        } else {
            if (!(view instanceof fo1)) {
                return;
            }
            messageObject = ((fo1) view).getMessageObject();
            if (messageObject.l0) {
                return;
            }
        }
        fi7 fi7Var = messageObject;
        if ((fi7Var.k instanceof TLRPC.TL_message_secret) || !fi7Var.z() || fi7Var.s3() || fi7Var.D == 27) {
            return;
        }
        TLRPC.Chat chat = yx1Var.e;
        if (chat == null || hh2.V(chat) || hh2.w(26, yx1Var.e)) {
            lm9.b(false);
            String T = yx1Var.getMediaDataController().T();
            if (T.startsWith("animated_")) {
                z = yx1Var.p6 >= 0;
                if (!z && (chatFull2 = yx1Var.x8) != null) {
                    z = hh2.w0(chatFull2, T);
                }
                if (z) {
                    yx1Var.Db(view, fi7Var, null, null, f, f2, pm9.b(T), true, false, false, false);
                    return;
                }
                return;
            }
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yx1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction == null || fi7Var.C4()) {
                return;
            }
            z = yx1Var.p6 >= 0;
            if (!z && (chatFull = yx1Var.x8) != null) {
                z = hh2.w0(chatFull, tL_availableReaction.reaction);
            }
            if (z) {
                yx1Var.Db(view, fi7Var, null, null, f, f2, pm9.c(tL_availableReaction), true, false, false, false);
            }
        }
    }
}
