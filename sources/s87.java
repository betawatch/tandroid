// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s87 implements v79 {
    public final /* synthetic */ e a;
    public final /* synthetic */ z87 b;

    public s87(z87 z87Var, e eVar) {
        this.b = z87Var;
        this.a = eVar;
    }

    @Override // v79
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        k89 k89Var2 = k89Var;
        if (k89Var2 != null) {
            z87 z87Var = this.b;
            r87 r87Var = z87Var.e0;
            p87 p87Var = z87Var.a0;
            int i = z87Var.c;
            if (r87Var != null) {
                boolean z5 = !wec.h(i).p() && k89Var2.d;
                fc2 fc2Var = z87Var.Q;
                if (fc2Var != null) {
                    a77 messageObject = fc2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = k89Var2.c;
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
                        z87Var.Q.z3(messageObject, z87Var.j(messageObject), z87Var.N.size() > 1, false, false, false);
                        z87Var.e0.setSelectedReactionAnimated(z4 ? null : k89Var2);
                        if (z87Var.e0.getReactionsWindow() != null && z87Var.e0.getReactionsWindow().m != null) {
                            l53 l53Var = z87Var.e0.getReactionsWindow().m;
                            if (z4) {
                                k89Var2 = null;
                            }
                            l53Var.setSelectedReaction(k89Var2);
                            z87Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    p87Var.c();
                    if (!z4) {
                        p87Var.n(z87Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    q87 q87Var = z87Var.X;
                    if (q87Var != null) {
                        q87Var.setEffect(messageObject.k.effect);
                    }
                    z87Var.m(messageObject.k.effect);
                } else if (z87Var.l0 != null) {
                    long j5 = k89Var2.c;
                    if (j5 == z87Var.I) {
                        z87Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        z87Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    q87 q87Var2 = z87Var.X;
                    if (q87Var2 != null) {
                        q87Var2.setEffect(j);
                    }
                    z87Var.m(z87Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = z87Var.I == 0 ? null : ef7.s1(i).Z0(z87Var.I);
                        ul ulVar = z87Var.J;
                        if (ulVar != null) {
                            if (z87Var.I == 0 || Z0 == null) {
                                ulVar.g(null, true);
                            } else {
                                ulVar.g(bw3.g(Z0.emoticon), true);
                            }
                        }
                        z87Var.e0.setSelectedReactionAnimated(z3 ? null : k89Var2);
                        if (z87Var.e0.getReactionsWindow() != null && z87Var.e0.getReactionsWindow().m != null) {
                            l53 l53Var2 = z87Var.e0.getReactionsWindow().m;
                            if (z3) {
                                k89Var2 = null;
                            }
                            l53Var2.setSelectedReaction(k89Var2);
                            z87Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    p87Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = z87Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        z87Var.a0.d(null, 0, null, new a77(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new e31(z87Var.G, z87Var.b).Q(R.raw.star_premium_2, 36, hl.O2(xd6.M0(2131754238, null), -1, 2, new bw1(eVar, (byte) 3), null)).j();
                }
                z87Var.H.invalidate();
            }
        }
    }

    @Override // v79
    public final boolean b() {
        return true;
    }

    @Override // v79
    public final boolean c() {
        return false;
    }

    @Override // v79
    public final boolean q() {
        return false;
    }

    @Override // v79
    public final void n() {
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
