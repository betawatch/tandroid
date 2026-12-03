// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ t87 c;
    public final /* synthetic */ cy5 d;

    public /* synthetic */ b20(f30 f30Var, cy5 cy5Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.d = cy5Var;
        this.c = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        cy5 cy5Var = this.d;
        t87 t87Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.G0(t87Var, true, new a20(f30Var, cy5Var, (byte) 4), false);
                break;
            case 1:
                long e = ygc.h(f30Var.a).e();
                int i = ygc.t0;
                int i2 = f30Var.a;
                if (i != i2) {
                    f30Var.v2.N0(i2);
                }
                if (t87Var.e1() < 0) {
                    if (t87Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) t87Var.F0();
                        t = null;
                    }
                    cy5Var.v();
                    wt2.v(null, 2131753894, new b41((FrameLayout) f30Var.b, f30Var.H0), R.raw.saved_messages, 36);
                    break;
                } else {
                    t = jg4.t(t87Var);
                    tL_document = null;
                }
                int i3 = f30Var.a;
                if (t != null) {
                    dda.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    dda B = dda.B(i3);
                    bda e2 = bda.e(tL_document, null, t87Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, f30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    b41.b0(Q).Q(R.raw.forward, 36, e == ygc.h(f30Var.a).e() ? pf6.M0(2131750451, null) : e > 0 ? pf6.a0(null, null, 2131750450, uh3.s(e)) : pf6.a0(null, null, 2131750455, uh3.s(e))).j();
                }
                cy5Var.v();
                wt2.v(null, 2131753894, new b41((FrameLayout) f30Var.b, f30Var.H0), R.raw.saved_messages, 36);
            case 2:
                f30Var.F0(t87Var);
                cy5Var.v();
                break;
            case 3:
                cy5Var.v();
                f30Var.B0(t87Var);
                break;
            case 4:
                cy5Var.v();
                f30Var.K0(t87Var);
                break;
            case 5:
                f30Var.G0(t87Var, false, new b20(f30Var, t87Var, cy5Var, (byte) 8), false);
                break;
            case 6:
                cy5Var.v();
                f30Var.B0(t87Var);
                break;
            case 7:
                cy5Var.v();
                f30Var.K0(t87Var);
                break;
            default:
                ug7 ug7Var = f30Var.l2;
                TLRPC.Document a = ug7Var.a();
                ug7Var.c.remove(t87Var);
                if (ug7Var.a() != a) {
                    ug7Var.e();
                }
                f30Var.m2.remove(t87Var);
                f30Var.p1.f();
                cy5Var.v();
                f30Var.J0(false);
                wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, f30Var.H0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ b20(f30 f30Var, t87 t87Var, cy5 cy5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = t87Var;
        this.d = cy5Var;
    }
}
