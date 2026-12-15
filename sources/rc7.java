// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rc7 implements fd9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ yc7 b;

    public rc7(yc7 yc7Var, e eVar) {
        this.b = yc7Var;
        this.a = eVar;
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        ud9 ud9Var2 = ud9Var;
        if (ud9Var2 != null) {
            yc7 yc7Var = this.b;
            qc7 qc7Var = yc7Var.e0;
            oc7 oc7Var = yc7Var.a0;
            int i = yc7Var.c;
            if (qc7Var != null) {
                boolean z5 = !wkc.h(i).p() && ud9Var2.d;
                yd2 yd2Var = yc7Var.Q;
                if (yd2Var != null) {
                    xa7 messageObject = yd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = ud9Var2.c;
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
                        yc7Var.Q.A3(messageObject, yc7Var.j(messageObject), yc7Var.N.size() > 1, false, false, false);
                        yc7Var.e0.setSelectedReactionAnimated(z4 ? null : ud9Var2);
                        if (yc7Var.e0.getReactionsWindow() != null && yc7Var.e0.getReactionsWindow().m != null) {
                            v73 v73Var = yc7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                ud9Var2 = null;
                            }
                            v73Var.setSelectedReaction(ud9Var2);
                            yc7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    oc7Var.c();
                    if (!z4) {
                        oc7Var.n(yc7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    pc7 pc7Var = yc7Var.X;
                    if (pc7Var != null) {
                        pc7Var.setEffect(messageObject.k.effect);
                    }
                    yc7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (yc7Var.l0 != null) {
                        long j4 = ud9Var2.c;
                        if (j4 == yc7Var.I) {
                            yc7Var.I = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            yc7Var.I = j4;
                            j = j4;
                            z3 = false;
                        }
                        pc7 pc7Var2 = yc7Var.X;
                        if (pc7Var2 != null) {
                            pc7Var2.setEffect(j);
                        }
                        yc7Var.m(yc7Var.I);
                        if (!z5) {
                            TLRPC.TL_availableEffect Z0 = yc7Var.I == 0 ? null : ij7.s1(i).Z0(yc7Var.I);
                            om omVar = yc7Var.J;
                            if (omVar != null) {
                                if (yc7Var.I == 0 || Z0 == null) {
                                    omVar.g(null, true);
                                } else {
                                    omVar.g(oy3.g(Z0.emoticon), true);
                                }
                            }
                            yc7Var.e0.setSelectedReactionAnimated(z3 ? null : ud9Var2);
                            if (yc7Var.e0.getReactionsWindow() != null && yc7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = yc7Var.e0.getReactionsWindow().m;
                                if (z3) {
                                    ud9Var2 = null;
                                }
                                v73Var2.setSelectedReaction(ud9Var2);
                                yc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        oc7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = yc7Var.I;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            yc7Var.a0.d(null, 0, null, new xa7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new m41(yc7Var.G, yc7Var.b).Q(R.raw.star_premium_2, 36, bm.Q2(fi6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                yc7Var.H.invalidate();
            }
        }
    }

    @Override // fd9
    public final boolean n() {
        return true;
    }

    @Override // fd9
    public final boolean o() {
        return false;
    }

    @Override // fd9
    public final boolean x() {
        return false;
    }

    @Override // fd9
    public final void v() {
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
