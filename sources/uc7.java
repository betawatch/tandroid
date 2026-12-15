// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uc7 implements id9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ bd7 b;

    public uc7(bd7 bd7Var, e eVar) {
        this.b = bd7Var;
        this.a = eVar;
    }

    @Override // id9
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        xd9 xd9Var2 = xd9Var;
        if (xd9Var2 != null) {
            bd7 bd7Var = this.b;
            tc7 tc7Var = bd7Var.e0;
            rc7 rc7Var = bd7Var.a0;
            int i = bd7Var.c;
            if (tc7Var != null) {
                boolean z5 = !dlc.h(i).p() && xd9Var2.d;
                yd2 yd2Var = bd7Var.Q;
                if (yd2Var != null) {
                    ab7 messageObject = yd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = xd9Var2.c;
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
                        bd7Var.Q.B3(messageObject, bd7Var.j(messageObject), bd7Var.N.size() > 1, false, false, false);
                        bd7Var.e0.setSelectedReactionAnimated(z4 ? null : xd9Var2);
                        if (bd7Var.e0.getReactionsWindow() != null && bd7Var.e0.getReactionsWindow().m != null) {
                            v73 v73Var = bd7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                xd9Var2 = null;
                            }
                            v73Var.setSelectedReaction(xd9Var2);
                            bd7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    rc7Var.c();
                    if (!z4) {
                        rc7Var.n(bd7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    sc7 sc7Var = bd7Var.X;
                    if (sc7Var != null) {
                        sc7Var.setEffect(messageObject.k.effect);
                    }
                    bd7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (bd7Var.l0 != null) {
                        long j4 = xd9Var2.c;
                        if (j4 == bd7Var.I) {
                            bd7Var.I = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            bd7Var.I = j4;
                            j = j4;
                            z3 = false;
                        }
                        sc7 sc7Var2 = bd7Var.X;
                        if (sc7Var2 != null) {
                            sc7Var2.setEffect(j);
                        }
                        bd7Var.m(bd7Var.I);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = bd7Var.I == 0 ? null : lj7.s1(i).Z0(bd7Var.I);
                            om omVar = bd7Var.J;
                            if (omVar != null) {
                                if (bd7Var.I == 0 || Z0 == null) {
                                    omVar.g(null, true);
                                } else {
                                    omVar.g(qy3.g(Z0.emoticon), true);
                                }
                            }
                            bd7Var.e0.setSelectedReactionAnimated(z3 ? null : xd9Var2);
                            if (bd7Var.e0.getReactionsWindow() != null && bd7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = bd7Var.e0.getReactionsWindow().m;
                                if (z3) {
                                    xd9Var2 = null;
                                }
                                v73Var2.setSelectedReaction(xd9Var2);
                                bd7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        rc7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = bd7Var.I;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            bd7Var.a0.d(null, 0, null, new ab7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new m41(bd7Var.G, bd7Var.b).Q(R.raw.star_premium_2, 36, bm.Q2(hi6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                bd7Var.H.invalidate();
            }
        }
    }

    @Override // id9
    public final boolean n() {
        return true;
    }

    @Override // id9
    public final boolean o() {
        return false;
    }

    @Override // id9
    public final boolean y() {
        return false;
    }

    @Override // id9
    public final void u() {
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
