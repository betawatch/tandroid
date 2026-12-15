// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ bb7 c;
    public final /* synthetic */ t06 d;

    public /* synthetic */ l20(p30 p30Var, t06 t06Var, bb7 bb7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = t06Var;
        this.c = bb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        t06 t06Var = this.d;
        bb7 bb7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.G0(bb7Var, true, new k20(p30Var, t06Var, (byte) 4), false);
                break;
            case 1:
                long e = glc.h(p30Var.a).e();
                int i = glc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.N0(i2);
                }
                if (bb7Var.f1() < 0) {
                    if (bb7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) bb7Var.F0();
                        t = null;
                    }
                    t06Var.v();
                    zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                    break;
                } else {
                    t = jo4.t(bb7Var);
                    tL_document = null;
                }
                int i3 = p30Var.a;
                if (t != null) {
                    rga.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    rga B = rga.B(i3);
                    pga e2 = pga.e(tL_document, null, bb7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41.b0(Q).Q(R.raw.forward, 36, e == glc.h(p30Var.a).e() ? ii6.M0(2131750449, null) : e > 0 ? ii6.a0(null, null, 2131750448, si3.s(e)) : ii6.a0(null, null, 2131750453, si3.s(e))).j();
                }
                t06Var.v();
                zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
            case 2:
                p30Var.F0(bb7Var);
                t06Var.v();
                break;
            case 3:
                t06Var.v();
                p30Var.B0(bb7Var);
                break;
            case 4:
                t06Var.v();
                p30Var.K0(bb7Var);
                break;
            case 5:
                p30Var.G0(bb7Var, false, new l20(p30Var, bb7Var, t06Var, (byte) 8), false);
                break;
            case 6:
                t06Var.v();
                p30Var.B0(bb7Var);
                break;
            case 7:
                t06Var.v();
                p30Var.K0(bb7Var);
                break;
            default:
                hj7 hj7Var = p30Var.l2;
                TLRPC.Document a = hj7Var.a();
                hj7Var.c.remove(bb7Var);
                if (hj7Var.a() != a) {
                    hj7Var.e();
                }
                p30Var.m2.remove(bb7Var);
                p30Var.p1.f();
                t06Var.v();
                p30Var.J0(false);
                zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ l20(p30 p30Var, bb7 bb7Var, t06 t06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = bb7Var;
        this.d = t06Var;
    }
}
