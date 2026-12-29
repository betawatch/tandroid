// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class td7 implements me9 {
    public final /* synthetic */ e a;
    public final /* synthetic */ be7 b;

    public td7(be7 be7Var, e eVar) {
        this.b = be7Var;
        this.a = eVar;
    }

    @Override // me9
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        byte b;
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        af9 af9Var2 = af9Var;
        if (af9Var2 != null) {
            be7 be7Var = this.b;
            sd7 sd7Var = be7Var.h0;
            qd7 qd7Var = be7Var.d0;
            int i = be7Var.c;
            if (sd7Var != null) {
                boolean z5 = !t9f.h(i).p() && af9Var2.d;
                pd2 pd2Var = be7Var.T;
                if (pd2Var != null) {
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j2 = message.effect;
                    long j3 = af9Var2.c;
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
                        be7Var.T.O3(messageObject, be7Var.j(messageObject), be7Var.Q.size() > 1, false, false);
                        be7Var.h0.setSelectedReactionAnimated(z4 ? null : af9Var2);
                        if (be7Var.h0.getReactionsWindow() != null && be7Var.h0.getReactionsWindow().m != null) {
                            y63 y63Var = be7Var.h0.getReactionsWindow().m;
                            if (z4) {
                                af9Var2 = null;
                            }
                            y63Var.setSelectedReaction(af9Var2);
                            be7Var.h0.getReactionsWindow().a.invalidate();
                        }
                    }
                    qd7Var.c();
                    if (!z4) {
                        qd7Var.n(be7Var.T, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    rd7 rd7Var = be7Var.a0;
                    if (rd7Var != null) {
                        rd7Var.setEffect(messageObject.k.effect);
                    }
                    be7Var.m(messageObject.k.effect);
                } else {
                    b = 4;
                    if (be7Var.o0 != null) {
                        long j4 = af9Var2.c;
                        if (j4 == be7Var.L) {
                            be7Var.L = 0L;
                            z3 = true;
                            j = 0;
                        } else {
                            be7Var.L = j4;
                            j = j4;
                            z3 = false;
                        }
                        rd7 rd7Var2 = be7Var.a0;
                        if (rd7Var2 != null) {
                            rd7Var2.setEffect(j);
                        }
                        be7Var.m(be7Var.L);
                        if (!z5) {
                            ksb b1 = be7Var.L == 0 ? null : mk7.w1(i).b1(be7Var.L);
                            an anVar = be7Var.M;
                            if (anVar != null) {
                                if (be7Var.L == 0 || b1 == null) {
                                    anVar.g(null, true);
                                } else {
                                    anVar.g(oz3.g(b1.emoticon), true);
                                }
                            }
                            be7Var.h0.setSelectedReactionAnimated(z3 ? null : af9Var2);
                            if (be7Var.h0.getReactionsWindow() != null && be7Var.h0.getReactionsWindow().m != null) {
                                y63 y63Var2 = be7Var.h0.getReactionsWindow().m;
                                if (z3) {
                                    af9Var2 = null;
                                }
                                y63Var2.setSelectedReaction(af9Var2);
                                be7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        qd7Var.c();
                        if (!z3) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j5 = be7Var.L;
                            tL_message.effect = j5;
                            if (j5 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            be7Var.d0.d(null, 0, null, new dc7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new v41(be7Var.J, be7Var.b).Q(R.raw.star_premium_2, 36, nm.S2(fj6.M0(2131754206, null), -1, 2, new xh0(eVar, b), null)).j();
                }
                be7Var.K.invalidate();
            }
        }
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    @Override // me9
    public final void b0() {
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
