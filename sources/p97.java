// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p97 implements b99 {
    public final /* synthetic */ e a;
    public final /* synthetic */ w97 b;

    public p97(w97 w97Var, e eVar) {
        this.b = w97Var;
        this.a = eVar;
    }

    @Override // b99
    public final boolean C0() {
        return false;
    }

    @Override // b99
    public final boolean O1() {
        return false;
    }

    @Override // b99
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        p99 p99Var2 = p99Var;
        if (p99Var2 != null) {
            w97 w97Var = this.b;
            o97 o97Var = w97Var.h0;
            m97 m97Var = w97Var.d0;
            int i = w97Var.c;
            if (o97Var != null) {
                boolean z5 = !zhf.h(i).p() && p99Var2.d;
                hc2 hc2Var = w97Var.T;
                if (hc2Var != null) {
                    z77 messageObject = hc2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    fac facVar = messageObject.k;
                    long j2 = facVar.effect;
                    long j3 = p99Var2.c;
                    b = 4;
                    int i2 = facVar.flags2;
                    if (j3 == j2) {
                        facVar.flags2 = i2 & (-5);
                        facVar.effect = 0L;
                        z4 = true;
                    } else {
                        facVar.flags2 = i2 | 4;
                        facVar.effect = j3;
                        z4 = false;
                    }
                    if (!z5) {
                        w97Var.T.O3(messageObject, w97Var.j(messageObject), w97Var.Q.size() > 1, false, false);
                        w97Var.h0.setSelectedReactionAnimated(z4 ? null : p99Var2);
                        if (w97Var.h0.getReactionsWindow() != null && w97Var.h0.getReactionsWindow().m != null) {
                            j53 j53Var = w97Var.h0.getReactionsWindow().m;
                            if (z4) {
                                p99Var2 = null;
                            }
                            j53Var.setSelectedReaction(p99Var2);
                            w97Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    m97Var.c();
                    if (!z4) {
                        m97Var.n(w97Var.T, 0, false, false);
                    }
                    if (z5) {
                        fac facVar2 = messageObject.k;
                        facVar2.effect = j2;
                        if (j2 == 0) {
                            facVar2.flags2 &= -5;
                        }
                    }
                    n97 n97Var = w97Var.a0;
                    if (n97Var != null) {
                        n97Var.setEffect(messageObject.k.effect);
                    }
                    w97Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (w97Var.o0 != null) {
                        long j4 = p99Var2.c;
                        if (j4 == w97Var.L) {
                            w97Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            w97Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        n97 n97Var2 = w97Var.a0;
                        if (n97Var2 != null) {
                            n97Var2.setEffect(j);
                        }
                        w97Var.m(w97Var.L);
                        if (!z5) {
                            alb b1 = w97Var.L == 0 ? null : gg7.w1(i).b1(w97Var.L);
                            cn cnVar = w97Var.M;
                            if (cnVar != null) {
                                if (w97Var.L == 0 || b1 == null) {
                                    cnVar.g(null, true);
                                } else {
                                    cnVar.g(wx3.g(b1.emoticon), true);
                                }
                            }
                            w97Var.h0.setSelectedReactionAnimated(z3 ? null : p99Var2);
                            if (w97Var.h0.getReactionsWindow() != null && w97Var.h0.getReactionsWindow().m != null) {
                                j53 j53Var2 = w97Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    p99Var2 = null;
                                }
                                j53Var2.setSelectedReaction(p99Var2);
                                w97Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        m97Var.c();
                        if (!z3) {
                            thc thcVar = new thc();
                            long j5 = w97Var.L;
                            thcVar.effect = j5;
                            if (j5 != 0) {
                                thcVar.flags2 |= 4;
                            }
                            w97Var.d0.d(null, 0, null, new z77(i, thcVar, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new j41(w97Var.J, w97Var.b).Q(R.raw.star_premium_2, 36, pm.S2(rf6.M0(2131754206, null), -1, 2, new rh0(eVar, b), null)).j();
                }
                w97Var.K.invalidate();
            }
        }
    }

    @Override // b99
    public final boolean p0() {
        return true;
    }

    @Override // b99
    public final void p1() {
    }

    @Override // b99
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
