// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oj7 implements ul9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ vj7 b;

    public oj7(vj7 vj7Var, e eVar) {
        this.b = vj7Var;
        this.a = eVar;
    }

    @Override // ul9
    public final boolean F0() {
        return false;
    }

    @Override // ul9
    public final boolean S() {
        return false;
    }

    @Override // ul9
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        jm9 jm9Var2 = jm9Var;
        if (jm9Var2 != null) {
            vj7 vj7Var = this.b;
            nj7 nj7Var = vj7Var.h0;
            lj7 lj7Var = vj7Var.d0;
            int i = vj7Var.c;
            if (nj7Var != null) {
                boolean z5 = !mfe.h(i).p() && jm9Var2.d;
                wf2 wf2Var = vj7Var.T;
                if (wf2Var != null) {
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = jm9Var2.c;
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
                        vj7Var.T.M3(messageObject, vj7Var.j(messageObject), vj7Var.Q.size() > 1, false, false);
                        vj7Var.h0.setSelectedReactionAnimated(z4 ? null : jm9Var2);
                        if (vj7Var.h0.getReactionsWindow() != null && vj7Var.h0.getReactionsWindow().m != null) {
                            t93 t93Var = vj7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                jm9Var2 = null;
                            }
                            t93Var.setSelectedReaction(jm9Var2);
                            vj7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    lj7Var.c();
                    if (!z4) {
                        lj7Var.n(vj7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    mj7 mj7Var = vj7Var.a0;
                    if (mj7Var != null) {
                        mj7Var.setEffect(messageObject.k.effect);
                    }
                    vj7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (vj7Var.o0 != null) {
                        long j4 = jm9Var2.c;
                        if (j4 == vj7Var.L) {
                            vj7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            vj7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        mj7 mj7Var2 = vj7Var.a0;
                        if (mj7Var2 != null) {
                            mj7Var2.setEffect(j);
                        }
                        vj7Var.m(vj7Var.L);
                        if (!z5) {
                            TLRPC.TL_availableEffect b1 = vj7Var.L == 0 ? null : kq7.w1(i).b1(vj7Var.L);
                            nn nnVar = vj7Var.M;
                            if (nnVar != null) {
                                if (vj7Var.L == 0 || b1 == null) {
                                    nnVar.g(null, true);
                                } else {
                                    nnVar.g(p24.g(b1.emoticon), true);
                                }
                            }
                            vj7Var.h0.setSelectedReactionAnimated(z3 ? null : jm9Var2);
                            if (vj7Var.h0.getReactionsWindow() != null && vj7Var.h0.getReactionsWindow().m != null) {
                                t93 t93Var2 = vj7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    jm9Var2 = null;
                                }
                                t93Var2.setSelectedReaction(jm9Var2);
                                vj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        lj7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = vj7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            vj7Var.d0.d(null, 0, null, new vh7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new x51(vj7Var.J, vj7Var.b).Q(R.raw.star_premium_2, 36, an.S2(qo6.M0(2131754206, null), -1, 2, new qi0(eVar, b), null)).j();
                }
                vj7Var.K.invalidate();
            }
        }
    }

    @Override // ul9
    public final boolean v() {
        return true;
    }

    @Override // ul9
    public final void x0() {
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
