// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class db7 implements hb9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ kb7 b;

    public db7(kb7 kb7Var, e eVar) {
        this.b = kb7Var;
        this.a = eVar;
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    @Override // hb9
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        wb9 wb9Var2 = wb9Var;
        if (wb9Var2 != null) {
            kb7 kb7Var = this.b;
            cb7 cb7Var = kb7Var.e0;
            ab7 ab7Var = kb7Var.a0;
            int i = kb7Var.c;
            if (cb7Var != null) {
                boolean z5 = !uic.h(i).p() && wb9Var2.d;
                qd2 qd2Var = kb7Var.Q;
                if (qd2Var != null) {
                    k97 messageObject = qd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = wb9Var2.c;
                    int i2 = message.flags2;
                    if (j4 == j3) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j4;
                        z4 = false;
                    }
                    if (z5) {
                        j2 = j3;
                    } else {
                        j2 = j3;
                        kb7Var.Q.w3(messageObject, kb7Var.j(messageObject), kb7Var.N.size() > 1, false, false, false);
                        kb7Var.e0.setSelectedReactionAnimated(z4 ? null : wb9Var2);
                        if (kb7Var.e0.getReactionsWindow() != null && kb7Var.e0.getReactionsWindow().m != null) {
                            d73 d73Var = kb7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                wb9Var2 = null;
                            }
                            d73Var.setSelectedReaction(wb9Var2);
                            kb7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ab7Var.c();
                    if (!z4) {
                        ab7Var.n(kb7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    bb7 bb7Var = kb7Var.X;
                    if (bb7Var != null) {
                        bb7Var.setEffect(messageObject.k.effect);
                    }
                    kb7Var.m(messageObject.k.effect);
                } else if (kb7Var.l0 != null) {
                    long j5 = wb9Var2.c;
                    if (j5 == kb7Var.I) {
                        kb7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        kb7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    bb7 bb7Var2 = kb7Var.X;
                    if (bb7Var2 != null) {
                        bb7Var2.setEffect(j);
                    }
                    kb7Var.m(kb7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = kb7Var.I == 0 ? null : qh7.s1(i).Z0(kb7Var.I);
                        hm hmVar = kb7Var.J;
                        if (hmVar != null) {
                            if (kb7Var.I == 0 || Z0 == null) {
                                hmVar.g(null, true);
                            } else {
                                hmVar.g(yx3.g(Z0.emoticon), true);
                            }
                        }
                        kb7Var.e0.setSelectedReactionAnimated(z3 ? null : wb9Var2);
                        if (kb7Var.e0.getReactionsWindow() != null && kb7Var.e0.getReactionsWindow().m != null) {
                            d73 d73Var2 = kb7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                wb9Var2 = null;
                            }
                            d73Var2.setSelectedReaction(wb9Var2);
                            kb7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ab7Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = kb7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        kb7Var.a0.d(null, 0, null, new k97(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new h41(kb7Var.G, kb7Var.b).Q(R.raw.star_premium_2, 36, ul.P2(fg6.M0(2131754238, null), -1, 2, new fx1(eVar, (byte) 3), null)).j();
                }
                kb7Var.H.invalidate();
            }
        }
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        return false;
    }

    @Override // hb9
    public final void z() {
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
