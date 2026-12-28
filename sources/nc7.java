// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nc7 implements uc9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ vc7 b;

    public nc7(vc7 vc7Var, e eVar) {
        this.b = vc7Var;
        this.a = eVar;
    }

    @Override // uc9
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        id9 id9Var2 = id9Var;
        if (id9Var2 != null) {
            vc7 vc7Var = this.b;
            mc7 mc7Var = vc7Var.h0;
            kc7 kc7Var = vc7Var.d0;
            int i = vc7Var.c;
            if (mc7Var != null) {
                boolean z5 = !b6f.h(i).p() && id9Var2.d;
                od2 od2Var = vc7Var.T;
                if (od2Var != null) {
                    xa7 messageObject = od2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = id9Var2.c;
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
                        vc7Var.T.M3(messageObject, vc7Var.j(messageObject), vc7Var.Q.size() > 1, false, false);
                        vc7Var.h0.setSelectedReactionAnimated(z4 ? null : id9Var2);
                        if (vc7Var.h0.getReactionsWindow() != null && vc7Var.h0.getReactionsWindow().m != null) {
                            x63 x63Var = vc7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                id9Var2 = null;
                            }
                            x63Var.setSelectedReaction(id9Var2);
                            vc7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    kc7Var.c();
                    if (!z4) {
                        kc7Var.n(vc7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    lc7 lc7Var = vc7Var.a0;
                    if (lc7Var != null) {
                        lc7Var.setEffect(messageObject.k.effect);
                    }
                    vc7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (vc7Var.o0 != null) {
                        long j4 = id9Var2.c;
                        if (j4 == vc7Var.L) {
                            vc7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            vc7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        lc7 lc7Var2 = vc7Var.a0;
                        if (lc7Var2 != null) {
                            lc7Var2.setEffect(j);
                        }
                        vc7Var.m(vc7Var.L);
                        if (!z5) {
                            cqb b1 = vc7Var.L == 0 ? null : gj7.w1(i).b1(vc7Var.L);
                            an anVar = vc7Var.M;
                            if (anVar != null) {
                                if (vc7Var.L == 0 || b1 == null) {
                                    anVar.g(null, true);
                                } else {
                                    anVar.g(nz3.g(b1.emoticon), true);
                                }
                            }
                            vc7Var.h0.setSelectedReactionAnimated(z3 ? null : id9Var2);
                            if (vc7Var.h0.getReactionsWindow() != null && vc7Var.h0.getReactionsWindow().m != null) {
                                x63 x63Var2 = vc7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    id9Var2 = null;
                                }
                                x63Var2.setSelectedReaction(id9Var2);
                                vc7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        kc7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = vc7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            vc7Var.d0.d(null, 0, null, new xa7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new u41(vc7Var.J, vc7Var.b).Q(R.raw.star_premium_2, 36, nm.S2(ki6.M0(2131754206, null), -1, 2, new xh0(eVar, b), null)).j();
                }
                vc7Var.K.invalidate();
            }
        }
    }

    @Override // uc9
    public final boolean J() {
        return true;
    }

    @Override // uc9
    public final boolean L() {
        return false;
    }

    @Override // uc9
    public final boolean n0() {
        return false;
    }

    @Override // uc9
    public final void b0() {
    }

    @Override // uc9
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
