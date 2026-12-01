// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t97 implements x89 {
    public final /* synthetic */ e a;
    public final /* synthetic */ aa7 b;

    public t97(aa7 aa7Var, e eVar) {
        this.b = aa7Var;
        this.a = eVar;
    }

    @Override // x89
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        long j;
        boolean z3;
        e eVar;
        boolean z4;
        long j2;
        m99 m99Var2 = m99Var;
        if (m99Var2 != null) {
            aa7 aa7Var = this.b;
            s97 s97Var = aa7Var.e0;
            q97 q97Var = aa7Var.a0;
            int i = aa7Var.c;
            if (s97Var != null) {
                boolean z5 = !bgc.h(i).p() && m99Var2.d;
                yc2 yc2Var = aa7Var.Q;
                if (yc2Var != null) {
                    a87 messageObject = yc2Var.getMessageObject();
                    if (messageObject == null) {
                        return;
                    }
                    TLRPC.Message message = messageObject.k;
                    long j3 = message.effect;
                    long j4 = m99Var2.c;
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
                        aa7Var.Q.z3(messageObject, aa7Var.j(messageObject), aa7Var.N.size() > 1, false, false, false);
                        aa7Var.e0.setSelectedReactionAnimated(z4 ? null : m99Var2);
                        if (aa7Var.e0.getReactionsWindow() != null && aa7Var.e0.getReactionsWindow().m != null) {
                            g63 g63Var = aa7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                m99Var2 = null;
                            }
                            g63Var.setSelectedReaction(m99Var2);
                            aa7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    q97Var.c();
                    if (!z4) {
                        q97Var.n(aa7Var.Q, 0, false, false);
                    }
                    if (z5) {
                        TLRPC.Message message2 = messageObject.k;
                        message2.effect = j2;
                        if (j2 == 0) {
                            message2.flags2 &= -5;
                        }
                    }
                    r97 r97Var = aa7Var.X;
                    if (r97Var != null) {
                        r97Var.setEffect(messageObject.k.effect);
                    }
                    aa7Var.m(messageObject.k.effect);
                } else if (aa7Var.l0 != null) {
                    long j5 = m99Var2.c;
                    if (j5 == aa7Var.I) {
                        aa7Var.I = 0L;
                        z3 = true;
                        j = 0;
                    } else {
                        aa7Var.I = j5;
                        j = j5;
                        z3 = false;
                    }
                    r97 r97Var2 = aa7Var.X;
                    if (r97Var2 != null) {
                        r97Var2.setEffect(j);
                    }
                    aa7Var.m(aa7Var.I);
                    if (!z5) {
                        TLRPC.TL_availableEffect Z0 = aa7Var.I == 0 ? null : fg7.s1(i).Z0(aa7Var.I);
                        tl tlVar = aa7Var.J;
                        if (tlVar != null) {
                            if (aa7Var.I == 0 || Z0 == null) {
                                tlVar.g(null, true);
                            } else {
                                tlVar.g(zw3.g(Z0.emoticon), true);
                            }
                        }
                        aa7Var.e0.setSelectedReactionAnimated(z3 ? null : m99Var2);
                        if (aa7Var.e0.getReactionsWindow() != null && aa7Var.e0.getReactionsWindow().m != null) {
                            g63 g63Var2 = aa7Var.e0.getReactionsWindow().m;
                            if (z3) {
                                m99Var2 = null;
                            }
                            g63Var2.setSelectedReaction(m99Var2);
                            aa7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    q97Var.c();
                    if (!z3) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j6 = aa7Var.I;
                        tL_message.effect = j6;
                        if (j6 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        aa7Var.a0.d(null, 0, null, new a87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z5 && (eVar = this.a) != null) {
                    new p31(aa7Var.G, aa7Var.b).Q(R.raw.star_premium_2, 36, gl.O2(ve6.M0(2131754238, null), -1, 2, new nw1(eVar, (byte) 3), null)).j();
                }
                aa7Var.H.invalidate();
            }
        }
    }

    @Override // x89
    public final boolean k() {
        return true;
    }

    @Override // x89
    public final boolean l() {
        return false;
    }

    @Override // x89
    public final boolean t() {
        return false;
    }

    @Override // x89
    public final void r() {
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
