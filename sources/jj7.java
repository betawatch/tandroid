// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jj7 implements al9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ qj7 b;

    public jj7(qj7 qj7Var, e eVar) {
        this.b = qj7Var;
        this.a = eVar;
    }

    @Override // al9
    public final boolean A() {
        return false;
    }

    @Override // al9
    public final boolean Q() {
        return false;
    }

    @Override // al9
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        pl9 pl9Var2 = pl9Var;
        if (pl9Var2 != null) {
            qj7 qj7Var = this.b;
            ij7 ij7Var = qj7Var.h0;
            gj7 gj7Var = qj7Var.d0;
            int i = qj7Var.c;
            if (ij7Var != null) {
                boolean z5 = !yuc.h(i).p() && pl9Var2.d;
                dg2 dg2Var = qj7Var.T;
                if (dg2Var != null) {
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = pl9Var2.c;
                    b = 4;
                    int i2 = message.flags2;
                    if (j3 == j2) {
                        message.flags2 = i2 & (-5);
                        message.effect = 0L;
                        z4 = true;
                    } else {
                        message.flags2 = i2 | 4;
                        message.effect = j3;
                        z4 = false;
                    }
                    if (!z5) {
                        qj7Var.T.L3(messageObject, qj7Var.j(messageObject), qj7Var.Q.size() > 1, false, false);
                        qj7Var.h0.setSelectedReactionAnimated(z4 ? null : pl9Var2);
                        if (qj7Var.h0.getReactionsWindow() != null && qj7Var.h0.getReactionsWindow().m != null) {
                            aa3 aa3Var = qj7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                pl9Var2 = null;
                            }
                            aa3Var.setSelectedReaction(pl9Var2);
                            qj7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    gj7Var.c();
                    if (!z4) {
                        gj7Var.n(qj7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    hj7 hj7Var = qj7Var.a0;
                    if (hj7Var != null) {
                        hj7Var.setEffect(messageObject.k.effect);
                    }
                    qj7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (qj7Var.o0 != null) {
                        long j4 = pl9Var2.c;
                        if (j4 == qj7Var.L) {
                            qj7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            qj7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        hj7 hj7Var2 = qj7Var.a0;
                        if (hj7Var2 != null) {
                            hj7Var2.setEffect(j);
                        }
                        qj7Var.m(qj7Var.L);
                        if (!z5) {
                            TLRPC.TL_availableEffect b1 = qj7Var.L == 0 ? null : cq7.w1(i).b1(qj7Var.L);
                            pn pnVar = qj7Var.M;
                            if (pnVar != null) {
                                if (qj7Var.L == 0 || b1 == null) {
                                    pnVar.g(null, true);
                                } else {
                                    pnVar.g(s24.g(b1.emoticon), true);
                                }
                            }
                            qj7Var.h0.setSelectedReactionAnimated(z3 ? null : pl9Var2);
                            if (qj7Var.h0.getReactionsWindow() != null && qj7Var.h0.getReactionsWindow().m != null) {
                                aa3 aa3Var2 = qj7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    pl9Var2 = null;
                                }
                                aa3Var2.setSelectedReaction(pl9Var2);
                                qj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        gj7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = qj7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            qj7Var.d0.d(null, 0, null, new qh7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new b61(qj7Var.J, qj7Var.b).Q(R.raw.star_premium_2, 36, cn.R2(uo6.M0(2131754206, null), -1, 2, new ti0(eVar, b), null)).j();
                }
                qj7Var.K.invalidate();
            }
        }
    }

    @Override // al9
    public final boolean z() {
        return true;
    }

    @Override // al9
    public final void M() {
    }

    @Override // al9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
