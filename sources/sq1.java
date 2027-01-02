// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sq1 implements p79, ss5 {
    public final /* synthetic */ ku1 a;

    public /* synthetic */ sq1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // p79
    public final boolean H(View view) {
        n57 b;
        a aVar;
        nlb nlbVar;
        ku1 ku1Var = this.a;
        if (!ku1Var.l8() && (!(view instanceof nb2) || !((nb2) view).f3())) {
            String T = ku1Var.getMediaDataController().T();
            tfb tfbVar = (tfb) ku1Var.getMediaDataController().r.get(T);
            if (tfbVar != null || (T != null && T.startsWith("animated_"))) {
                boolean z = ku1Var.q6 >= 0;
                if (!z && (nlbVar = ku1Var.y8) != null) {
                    if (tfbVar != null) {
                        T = tfbVar.reaction;
                    }
                    z = lc2.w0(nlbVar, T);
                }
                if (z && (b = kmh.b(view)) != null && !b.l0 && !b.B4() && b.z() && !b.m3()) {
                    aVar = ((e) ku1Var).actionBar;
                    if (!aVar.D() && !ku1Var.B() && !ku1Var.f8() && !b.E4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        nb2 nb2Var;
        n57 messageObject;
        n57 messageObject2;
        int i2;
        ave aveVar;
        ku1 ku1Var = this.a;
        z = ((e) ku1Var).inPreviewMode;
        if (z) {
            return;
        }
        ku1Var.W4 = true;
        boolean z2 = view instanceof pl1;
        if (z2 && (messageObject2 = ((pl1) view).getMessageObject()) != null) {
            b9c b9cVar = messageObject2.k.action;
            if (b9cVar instanceof tcc) {
                tcc tccVar = (tcc) b9cVar;
                if (tccVar.expires <= ku1Var.getConnectionsManager().getCurrentTime() || messageObject2.b4() || n57.E0(messageObject2.k) != 777000) {
                    return;
                }
                Activity parentActivity = ku1Var.getParentActivity();
                i2 = ((e) ku1Var).currentAccount;
                long j = tccVar.session_id;
                int j1 = messageObject2.j1();
                aveVar = ((e) ku1Var).resourceProvider;
                e85.q(parentActivity, i2, j, j1, aveVar, null);
                return;
            }
        }
        boolean z3 = false;
        if (z2) {
            pl1 pl1Var = (pl1) view;
            if (pl1Var.getMessageObject().l0) {
                if (ku1Var.yb) {
                    return;
                }
                Bundle bundle = new Bundle();
                int i3 = pl1Var.getMessageObject().k.date;
                bundle.putLong("dialog_id", ku1Var.q6);
                bundle.putLong("topic_id", ku1Var.b());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                k91 k91Var = new k91(0, i3, bundle);
                k91Var.R = ku1Var;
                ku1Var.presentFragment(k91Var);
                return;
            }
            if (pl1Var.getMessageObject() != null && (pl1Var.getMessageObject().k.action instanceof d9c)) {
                ku1Var.getNotificationCenter().k(jq7.t3, Long.valueOf(ku1Var.q6));
                return;
            }
        }
        if (z2) {
            pl1 pl1Var2 = (pl1) view;
            if (pl1Var2.getMessageObject() != null && (pl1Var2.getMessageObject().k.action instanceof bcc)) {
                pm.i3(new ze((Object) this, pl1Var2.getMessageObject().S1(), (byte) 17), 16L);
                return;
            }
        }
        aVar = ((e) ku1Var).actionBar;
        if (aVar.D() || ku1Var.m8()) {
            if (view instanceof nb2) {
                jt1 jt1Var = ku1Var.D9;
                nb2 nb2Var2 = (nb2) view;
                if (jt1Var.y(nb2Var2.getMessageObject())) {
                    return;
                } else {
                    z3 = !nb2Var2.Q2(f);
                }
            }
            ku1Var.cb(view, f, f2, z3);
            return;
        }
        if (!(view instanceof nb2) || (messageObject = (nb2Var = (nb2) view).getMessageObject()) == null || messageObject.D != 27) {
            ku1Var.f6(view, true, false, f, f2, true, false, false);
            return;
        }
        messageObject.o6();
        messageObject.M1 = true;
        nb2Var.P1();
        view.requestLayout();
        if (i >= 0) {
            ku1Var.H0.g(i);
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
        n57 messageObject;
        boolean z;
        nlb nlbVar;
        nlb nlbVar2;
        ku1 ku1Var = this.a;
        if (ku1Var.getParentActivity() == null || ku1Var.B() || ku1Var.f8() || ku1Var.isInPreviewMode() || ku1Var.l8()) {
            return;
        }
        if (view instanceof nb2) {
            messageObject = ((nb2) view).getPrimaryMessageObject();
        } else {
            if (!(view instanceof pl1)) {
                return;
            }
            messageObject = ((pl1) view).getMessageObject();
            if (messageObject.l0) {
                return;
            }
        }
        n57 n57Var = messageObject;
        if ((n57Var.k instanceof TLRPC.TL_message_secret) || !n57Var.z() || n57Var.u3() || n57Var.D == 27) {
            return;
        }
        jlb jlbVar = ku1Var.e;
        if (jlbVar == null || lc2.V(jlbVar) || lc2.w(26, ku1Var.e)) {
            w59.b(false);
            String T = ku1Var.getMediaDataController().T();
            if (T.startsWith("animated_")) {
                z = ku1Var.q6 >= 0;
                if (!z && (nlbVar2 = ku1Var.y8) != null) {
                    z = lc2.w0(nlbVar2, T);
                }
                if (z) {
                    ku1Var.Hb(view, n57Var, null, null, f, f2, a69.c(T), true, false, false, false);
                    return;
                }
                return;
            }
            tfb tfbVar = (tfb) ku1Var.getMediaDataController().r.get(T);
            if (tfbVar == null || n57Var.E4()) {
                return;
            }
            z = ku1Var.q6 >= 0;
            if (!z && (nlbVar = ku1Var.y8) != null) {
                z = lc2.w0(nlbVar, tfbVar.reaction);
            }
            if (z) {
                ku1Var.Hb(view, n57Var, null, null, f, f2, a69.b(tfbVar), true, false, false, false);
            }
        }
    }
}
