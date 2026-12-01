// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;
    public final /* synthetic */ a87 c;
    public final /* synthetic */ ix5 d;

    public /* synthetic */ o10(s20 s20Var, ix5 ix5Var, a87 a87Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.d = ix5Var;
        this.c = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList u;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        ix5 ix5Var = this.d;
        a87 a87Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                s20Var.G0(a87Var, true, new n10(s20Var, ix5Var, (byte) 4), false);
                break;
            case 1:
                long e = bgc.h(s20Var.a).e();
                int i = bgc.t0;
                int i2 = s20Var.a;
                if (i != i2) {
                    s20Var.v2.N0(i2);
                }
                if (a87Var.e1() < 0) {
                    if (a87Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) a87Var.F0();
                        u = null;
                    }
                    ix5Var.v();
                    et2.u(null, 2131753894, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.saved_messages, 36);
                    break;
                } else {
                    u = of4.u(a87Var);
                    tL_document = null;
                }
                int i3 = s20Var.a;
                if (u != null) {
                    nca.B(i3).p0(u, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    nca B = nca.B(i3);
                    lca e2 = lca.e(tL_document, null, a87Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, s20Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    p31.b0(Q).Q(R.raw.forward, 36, e == bgc.h(s20Var.a).e() ? ve6.M0(2131750451, null) : e > 0 ? ve6.a0(null, null, 2131750450, bh3.s(e)) : ve6.a0(null, null, 2131750455, bh3.s(e))).j();
                }
                ix5Var.v();
                et2.u(null, 2131753894, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.saved_messages, 36);
            case 2:
                s20Var.F0(a87Var);
                ix5Var.v();
                break;
            case 3:
                ix5Var.v();
                s20Var.B0(a87Var);
                break;
            case 4:
                ix5Var.v();
                s20Var.K0(a87Var);
                break;
            case 5:
                s20Var.G0(a87Var, false, new o10(s20Var, a87Var, ix5Var, (byte) 8), false);
                break;
            case 6:
                ix5Var.v();
                s20Var.B0(a87Var);
                break;
            case 7:
                ix5Var.v();
                s20Var.K0(a87Var);
                break;
            default:
                ag7 ag7Var = s20Var.l2;
                TLRPC.Document a = ag7Var.a();
                ag7Var.c.remove(a87Var);
                if (ag7Var.a() != a) {
                    ag7Var.e();
                }
                s20Var.m2.remove(a87Var);
                s20Var.p1.f();
                ix5Var.v();
                s20Var.J0(false);
                et2.u(null, 2131753896, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ o10(s20 s20Var, a87 a87Var, ix5 ix5Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = a87Var;
        this.d = ix5Var;
    }
}
