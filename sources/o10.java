// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ hx5 d;

    public /* synthetic */ o10(s20 s20Var, hx5 hx5Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.d = hx5Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList u;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        hx5 hx5Var = this.d;
        z77 z77Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                s20Var.G0(z77Var, true, new n10(s20Var, hx5Var, (byte) 4), false);
                break;
            case 1:
                long e = dgc.h(s20Var.a).e();
                int i = dgc.t0;
                int i2 = s20Var.a;
                if (i != i2) {
                    s20Var.v2.N0(i2);
                }
                if (z77Var.e1() < 0) {
                    if (z77Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) z77Var.F0();
                        u = null;
                    }
                    hx5Var.v();
                    et2.u(null, 2131753894, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.saved_messages, 36);
                    break;
                } else {
                    u = nf4.u(z77Var);
                    tL_document = null;
                }
                int i3 = s20Var.a;
                if (u != null) {
                    oca.B(i3).p0(u, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    oca B = oca.B(i3);
                    mca e2 = mca.e(tL_document, null, z77Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, s20Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    p31.b0(Q).Q(R.raw.forward, 36, e == dgc.h(s20Var.a).e() ? ue6.M0(2131750451, null) : e > 0 ? ue6.a0(null, null, 2131750450, bh3.s(e)) : ue6.a0(null, null, 2131750455, bh3.s(e))).j();
                }
                hx5Var.v();
                et2.u(null, 2131753894, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.saved_messages, 36);
            case 2:
                s20Var.F0(z77Var);
                hx5Var.v();
                break;
            case 3:
                hx5Var.v();
                s20Var.B0(z77Var);
                break;
            case 4:
                hx5Var.v();
                s20Var.K0(z77Var);
                break;
            case 5:
                s20Var.G0(z77Var, false, new o10(s20Var, z77Var, hx5Var, (byte) 8), false);
                break;
            case 6:
                hx5Var.v();
                s20Var.B0(z77Var);
                break;
            case 7:
                hx5Var.v();
                s20Var.K0(z77Var);
                break;
            default:
                ag7 ag7Var = s20Var.l2;
                TLRPC.Document a = ag7Var.a();
                ag7Var.c.remove(z77Var);
                if (ag7Var.a() != a) {
                    ag7Var.e();
                }
                s20Var.m2.remove(z77Var);
                s20Var.p1.f();
                hx5Var.v();
                s20Var.J0(false);
                et2.u(null, 2131753896, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ o10(s20 s20Var, z77 z77Var, hx5 hx5Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = z77Var;
        this.d = hx5Var;
    }
}
