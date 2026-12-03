// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class la7 implements p99 {
    public final /* synthetic */ e a;
    public final /* synthetic */ sa7 b;

    public la7(sa7 sa7Var, e eVar) {
        this.b = sa7Var;
        this.a = eVar;
    }

    @Override // p99
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        ea9 ea9Var2 = ea9Var;
        if (ea9Var2 != null) {
            sa7 sa7Var = this.b;
            ka7 ka7Var = sa7Var.e0;
            ia7 ia7Var = sa7Var.a0;
            int i = sa7Var.c;
            if (ka7Var != null) {
                boolean z5 = !xgc.h(i).p() && ea9Var2.d;
                ld2 ld2Var = sa7Var.Q;
                if (ld2Var != null) {
                    s87 messageObject = ld2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = ea9Var2.c;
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
                        sa7Var.Q.z3(messageObject, sa7Var.j(messageObject), sa7Var.N.size() > 1, false, false, false);
                        sa7Var.e0.setSelectedReactionAnimated(z4 ? null : ea9Var2);
                        if (sa7Var.e0.getReactionsWindow() != null && sa7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var = sa7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                ea9Var2 = null;
                            }
                            z63Var.setSelectedReaction(ea9Var2);
                            sa7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ia7Var.c();
                    if (!z4) {
                        ia7Var.n(sa7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    ja7 ja7Var = sa7Var.X;
                    if (ja7Var != null) {
                        ja7Var.setEffect(messageObject.k.effect);
                    }
                    sa7Var.m(messageObject.k.effect);
                } else if (sa7Var.l0 != null) {
                    long j5 = ea9Var2.c;
                    if (j5 == sa7Var.I) {
                        sa7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        sa7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    ja7 ja7Var2 = sa7Var.X;
                    if (ja7Var2 != null) {
                        ja7Var2.setEffect(j);
                    }
                    sa7Var.m(sa7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = sa7Var.I == 0 ? null : yg7.s1(i).Z0(sa7Var.I);
                        bm bmVar = sa7Var.J;
                        if (bmVar != null) {
                            if (sa7Var.I == 0 || Z0 == null) {
                                bmVar.g(null, true);
                            } else {
                                bmVar.g(sx3.g(Z0.emoticon), true);
                            }
                        }
                        sa7Var.e0.setSelectedReactionAnimated(z3 ? null : ea9Var2);
                        if (sa7Var.e0.getReactionsWindow() != null && sa7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var2 = sa7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                ea9Var2 = null;
                            }
                            z63Var2.setSelectedReaction(ea9Var2);
                            sa7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ia7Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = sa7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        sa7Var.a0.d(null, 0, null, new s87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new b41(sa7Var.G, sa7Var.b).Q(R.raw.star_premium_2, 36, ol.O2(of6.M0(2131754238, null), -1, 2, new ax1(eVar, (byte) 3), null)).j();
                }
                sa7Var.H.invalidate();
            }
        }
    }

    @Override // p99
    public final boolean l() {
        return true;
    }

    @Override // p99
    public final boolean m() {
        return false;
    }

    @Override // p99
    public final boolean u() {
        return false;
    }

    @Override // p99
    public final void r() {
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
