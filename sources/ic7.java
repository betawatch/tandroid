// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ic7 implements mc9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ pc7 b;

    public ic7(pc7 pc7Var, e eVar) {
        this.b = pc7Var;
        this.a = eVar;
    }

    @Override // mc9
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        bd9 bd9Var2 = bd9Var;
        if (bd9Var2 != null) {
            pc7 pc7Var = this.b;
            hc7 hc7Var = pc7Var.e0;
            fc7 fc7Var = pc7Var.a0;
            int i = pc7Var.c;
            if (hc7Var != null) {
                boolean z5 = !njc.h(i).p() && bd9Var2.d;
                vd2 vd2Var = pc7Var.Q;
                if (vd2Var != null) {
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = bd9Var2.c;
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
                        pc7Var.Q.w3(messageObject, pc7Var.j(messageObject), pc7Var.N.size() > 1, false, false, false);
                        pc7Var.e0.setSelectedReactionAnimated(z4 ? null : bd9Var2);
                        if (pc7Var.e0.getReactionsWindow() != null && pc7Var.e0.getReactionsWindow().m != null) {
                            j73 j73Var = pc7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                bd9Var2 = null;
                            }
                            j73Var.setSelectedReaction(bd9Var2);
                            pc7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    fc7Var.c();
                    if (!z4) {
                        fc7Var.n(pc7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    gc7 gc7Var = pc7Var.X;
                    if (gc7Var != null) {
                        gc7Var.setEffect(messageObject.k.effect);
                    }
                    pc7Var.m(messageObject.k.effect);
                } else if (pc7Var.l0 != null) {
                    long j5 = bd9Var2.c;
                    if (j5 == pc7Var.I) {
                        pc7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        pc7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    gc7 gc7Var2 = pc7Var.X;
                    if (gc7Var2 != null) {
                        gc7Var2.setEffect(j);
                    }
                    pc7Var.m(pc7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = pc7Var.I == 0 ? null : xi7.s1(i).Z0(pc7Var.I);
                        om omVar = pc7Var.J;
                        if (omVar != null) {
                            if (pc7Var.I == 0 || Z0 == null) {
                                omVar.g(null, true);
                            } else {
                                omVar.g(dy3.g(Z0.emoticon), true);
                            }
                        }
                        pc7Var.e0.setSelectedReactionAnimated(z3 ? null : bd9Var2);
                        if (pc7Var.e0.getReactionsWindow() != null && pc7Var.e0.getReactionsWindow().m != null) {
                            j73 j73Var2 = pc7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                bd9Var2 = null;
                            }
                            j73Var2.setSelectedReaction(bd9Var2);
                            pc7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    fc7Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = pc7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        pc7Var.a0.d(null, 0, null, new pa7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new m41(pc7Var.G, pc7Var.b).Q(R.raw.star_premium_2, 36, bm.Q2(kh6.M0(2131754238, null), -1, 2, new jx1(eVar, (byte) 3), null)).j();
                }
                pc7Var.H.invalidate();
            }
        }
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        return false;
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }

    @Override // mc9
    public final void s() {
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
