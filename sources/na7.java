// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class na7 implements r99 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ua7 b;

    public na7(ua7 ua7Var, e eVar) {
        this.b = ua7Var;
        this.a = eVar;
    }

    @Override // r99
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        ga9 ga9Var2 = ga9Var;
        if (ga9Var2 != null) {
            ua7 ua7Var = this.b;
            ma7 ma7Var = ua7Var.e0;
            ka7 ka7Var = ua7Var.a0;
            int i = ua7Var.c;
            if (ma7Var != null) {
                boolean z5 = !ygc.h(i).p() && ga9Var2.d;
                md2 md2Var = ua7Var.Q;
                if (md2Var != null) {
                    u87 messageObject = md2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = ga9Var2.c;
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
                        ua7Var.Q.z3(messageObject, ua7Var.j(messageObject), ua7Var.N.size() > 1, false, false, false);
                        ua7Var.e0.setSelectedReactionAnimated(z4 ? null : ga9Var2);
                        if (ua7Var.e0.getReactionsWindow() != null && ua7Var.e0.getReactionsWindow().m != null) {
                            a73 a73Var = ua7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                ga9Var2 = null;
                            }
                            a73Var.setSelectedReaction(ga9Var2);
                            ua7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ka7Var.c();
                    if (!z4) {
                        ka7Var.n(ua7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    la7 la7Var = ua7Var.X;
                    if (la7Var != null) {
                        la7Var.setEffect(messageObject.k.effect);
                    }
                    ua7Var.m(messageObject.k.effect);
                } else if (ua7Var.l0 != null) {
                    long j5 = ga9Var2.c;
                    if (j5 == ua7Var.I) {
                        ua7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        ua7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    la7 la7Var2 = ua7Var.X;
                    if (la7Var2 != null) {
                        la7Var2.setEffect(j);
                    }
                    ua7Var.m(ua7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = ua7Var.I == 0 ? null : ah7.s1(i).Z0(ua7Var.I);
                        cm cmVar = ua7Var.J;
                        if (cmVar != null) {
                            if (ua7Var.I == 0 || Z0 == null) {
                                cmVar.g(null, true);
                            } else {
                                cmVar.g(tx3.g(Z0.emoticon), true);
                            }
                        }
                        ua7Var.e0.setSelectedReactionAnimated(z3 ? null : ga9Var2);
                        if (ua7Var.e0.getReactionsWindow() != null && ua7Var.e0.getReactionsWindow().m != null) {
                            a73 a73Var2 = ua7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                ga9Var2 = null;
                            }
                            a73Var2.setSelectedReaction(ga9Var2);
                            ua7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ka7Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = ua7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        ua7Var.a0.d(null, 0, null, new u87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new c41(ua7Var.G, ua7Var.b).Q(R.raw.star_premium_2, 36, pl.P2(qf6.M0(2131754238, null), -1, 2, new bx1(eVar, (byte) 3), null)).j();
                }
                ua7Var.H.invalidate();
            }
        }
    }

    @Override // r99
    public final boolean l() {
        return true;
    }

    @Override // r99
    public final boolean m() {
        return false;
    }

    @Override // r99
    public final boolean u() {
        return false;
    }

    @Override // r99
    public final void r() {
    }

    @Override // r99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
