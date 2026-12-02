// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ma7 implements q99 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ta7 b;

    public ma7(ta7 ta7Var, e eVar) {
        this.b = ta7Var;
        this.a = eVar;
    }

    @Override // q99
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        fa9 fa9Var2 = fa9Var;
        if (fa9Var2 != null) {
            ta7 ta7Var = this.b;
            la7 la7Var = ta7Var.e0;
            ja7 ja7Var = ta7Var.a0;
            int i = ta7Var.c;
            if (la7Var != null) {
                boolean z5 = !ygc.h(i).p() && fa9Var2.d;
                ld2 ld2Var = ta7Var.Q;
                if (ld2Var != null) {
                    t87 messageObject = ld2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = fa9Var2.c;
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
                        ta7Var.Q.z3(messageObject, ta7Var.j(messageObject), ta7Var.N.size() > 1, false, false, false);
                        ta7Var.e0.setSelectedReactionAnimated(z4 ? null : fa9Var2);
                        if (ta7Var.e0.getReactionsWindow() != null && ta7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var = ta7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                fa9Var2 = null;
                            }
                            z63Var.setSelectedReaction(fa9Var2);
                            ta7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ja7Var.c();
                    if (!z4) {
                        ja7Var.n(ta7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    ka7 ka7Var = ta7Var.X;
                    if (ka7Var != null) {
                        ka7Var.setEffect(messageObject.k.effect);
                    }
                    ta7Var.m(messageObject.k.effect);
                } else if (ta7Var.l0 != null) {
                    long j5 = fa9Var2.c;
                    if (j5 == ta7Var.I) {
                        ta7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        ta7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    ka7 ka7Var2 = ta7Var.X;
                    if (ka7Var2 != null) {
                        ka7Var2.setEffect(j);
                    }
                    ta7Var.m(ta7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = ta7Var.I == 0 ? null : zg7.s1(i).Z0(ta7Var.I);
                        bm bmVar = ta7Var.J;
                        if (bmVar != null) {
                            if (ta7Var.I == 0 || Z0 == null) {
                                bmVar.g(null, true);
                            } else {
                                bmVar.g(sx3.g(Z0.emoticon), true);
                            }
                        }
                        ta7Var.e0.setSelectedReactionAnimated(z3 ? null : fa9Var2);
                        if (ta7Var.e0.getReactionsWindow() != null && ta7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var2 = ta7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                fa9Var2 = null;
                            }
                            z63Var2.setSelectedReaction(fa9Var2);
                            ta7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ja7Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = ta7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        ta7Var.a0.d(null, 0, null, new t87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new b41(ta7Var.G, ta7Var.b).Q(R.raw.star_premium_2, 36, ol.O2(pf6.M0(2131754238, null), -1, 2, new ax1(eVar, (byte) 3), null)).j();
                }
                ta7Var.H.invalidate();
            }
        }
    }

    @Override // q99
    public final boolean l() {
        return true;
    }

    @Override // q99
    public final boolean m() {
        return false;
    }

    @Override // q99
    public final boolean u() {
        return false;
    }

    @Override // q99
    public final void r() {
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
