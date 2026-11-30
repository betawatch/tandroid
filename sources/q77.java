// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q77 implements p69 {
    public final /* synthetic */ e a;
    public final /* synthetic */ x77 b;

    public q77(x77 x77Var, e eVar) {
        this.b = x77Var;
        this.a = eVar;
    }

    @Override // p69
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        e79 e79Var2 = e79Var;
        if (e79Var2 != null) {
            x77 x77Var = this.b;
            p77 p77Var = x77Var.e0;
            n77 n77Var = x77Var.a0;
            int i = x77Var.c;
            if (p77Var != null) {
                boolean z5 = !pdc.h(i).p() && e79Var2.d;
                ec2 ec2Var = x77Var.Q;
                if (ec2Var != null) {
                    y57 messageObject = ec2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = e79Var2.c;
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
                        x77Var.Q.z3(messageObject, x77Var.j(messageObject), x77Var.N.size() > 1, false, false, false);
                        x77Var.e0.setSelectedReactionAnimated(z4 ? null : e79Var2);
                        if (x77Var.e0.getReactionsWindow() != null && x77Var.e0.getReactionsWindow().m != null) {
                            j53 j53Var = x77Var.e0.getReactionsWindow().m;
                            if (z4) {
                                e79Var2 = null;
                            }
                            j53Var.setSelectedReaction(e79Var2);
                            x77Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    n77Var.c();
                    if (!z4) {
                        n77Var.n(x77Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    o77 o77Var = x77Var.X;
                    if (o77Var != null) {
                        o77Var.setEffect(messageObject.k.effect);
                    }
                    x77Var.m(messageObject.k.effect);
                } else if (x77Var.l0 != null) {
                    long j5 = e79Var2.c;
                    if (j5 == x77Var.I) {
                        x77Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        x77Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    o77 o77Var2 = x77Var.X;
                    if (o77Var2 != null) {
                        o77Var2.setEffect(j);
                    }
                    x77Var.m(x77Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = x77Var.I == 0 ? null : ce7.s1(i).Z0(x77Var.I);
                        tl tlVar = x77Var.J;
                        if (tlVar != null) {
                            if (x77Var.I == 0 || Z0 == null) {
                                tlVar.g(null, true);
                            } else {
                                tlVar.g(yv3.g(Z0.emoticon), true);
                            }
                        }
                        x77Var.e0.setSelectedReactionAnimated(z3 ? null : e79Var2);
                        if (x77Var.e0.getReactionsWindow() != null && x77Var.e0.getReactionsWindow().m != null) {
                            j53 j53Var2 = x77Var.e0.getReactionsWindow().m;
                            if (z3) {
                                e79Var2 = null;
                            }
                            j53Var2.setSelectedReaction(e79Var2);
                            x77Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    n77Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = x77Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        x77Var.a0.d(null, 0, null, new y57(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new e31(x77Var.G, x77Var.b).Q(R.raw.star_premium_2, 36, gl.O2(sc6.M0(2131754238, null), -1, 2, new bw1(eVar, (byte) 3), null)).j();
                }
                x77Var.H.invalidate();
            }
        }
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    @Override // p69
    public final boolean c() {
        return false;
    }

    @Override // p69
    public final boolean n() {
        return false;
    }

    @Override // p69
    public final void k() {
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
