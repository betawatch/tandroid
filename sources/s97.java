// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s97 implements z89 {
    public final /* synthetic */ e a;
    public final /* synthetic */ z97 b;

    public s97(z97 z97Var, e eVar) {
        this.b = z97Var;
        this.a = eVar;
    }

    @Override // z89
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        o99 o99Var2 = o99Var;
        if (o99Var2 != null) {
            z97 z97Var = this.b;
            r97 r97Var = z97Var.e0;
            p97 p97Var = z97Var.a0;
            int i = z97Var.c;
            if (r97Var != null) {
                boolean z5 = !dgc.h(i).p() && o99Var2.d;
                yc2 yc2Var = z97Var.Q;
                if (yc2Var != null) {
                    z77 messageObject = yc2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = o99Var2.c;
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
                        z97Var.Q.z3(messageObject, z97Var.j(messageObject), z97Var.N.size() > 1, false, false, false);
                        z97Var.e0.setSelectedReactionAnimated(z4 ? null : o99Var2);
                        if (z97Var.e0.getReactionsWindow() != null && z97Var.e0.getReactionsWindow().m != null) {
                            g63 g63Var = z97Var.e0.getReactionsWindow().m;
                            if (z4) {
                                o99Var2 = null;
                            }
                            g63Var.setSelectedReaction(o99Var2);
                            z97Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    p97Var.c();
                    if (!z4) {
                        p97Var.n(z97Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    q97 q97Var = z97Var.X;
                    if (q97Var != null) {
                        q97Var.setEffect(messageObject.k.effect);
                    }
                    z97Var.m(messageObject.k.effect);
                } else if (z97Var.l0 != null) {
                    long j5 = o99Var2.c;
                    if (j5 == z97Var.I) {
                        z97Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        z97Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    q97 q97Var2 = z97Var.X;
                    if (q97Var2 != null) {
                        q97Var2.setEffect(j);
                    }
                    z97Var.m(z97Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = z97Var.I == 0 ? null : fg7.s1(i).Z0(z97Var.I);
                        tl tlVar = z97Var.J;
                        if (tlVar != null) {
                            if (z97Var.I == 0 || Z0 == null) {
                                tlVar.g(null, true);
                            } else {
                                tlVar.g(yw3.g(Z0.emoticon), true);
                            }
                        }
                        z97Var.e0.setSelectedReactionAnimated(z3 ? null : o99Var2);
                        if (z97Var.e0.getReactionsWindow() != null && z97Var.e0.getReactionsWindow().m != null) {
                            g63 g63Var2 = z97Var.e0.getReactionsWindow().m;
                            if (z3) {
                                o99Var2 = null;
                            }
                            g63Var2.setSelectedReaction(o99Var2);
                            z97Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    p97Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = z97Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        z97Var.a0.d(null, 0, null, new z77(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new p31(z97Var.G, z97Var.b).Q(R.raw.star_premium_2, 36, gl.O2(ue6.M0(2131754238, null), -1, 2, new nw1(eVar, (byte) 3), null)).j();
                }
                z97Var.H.invalidate();
            }
        }
    }

    @Override // z89
    public final boolean k() {
        return true;
    }

    @Override // z89
    public final boolean l() {
        return false;
    }

    @Override // z89
    public final boolean t() {
        return false;
    }

    @Override // z89
    public final void r() {
    }

    @Override // z89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
