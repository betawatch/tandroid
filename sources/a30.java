// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ wx5 d;

    public /* synthetic */ a30(e40 e40Var, wx5 wx5Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = e40Var;
        this.d = wx5Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        wx5 wx5Var = this.d;
        z77 z77Var = this.c;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                e40Var.H0(z77Var, true, new z20(e40Var, wx5Var, (byte) 4), false);
                break;
            case 1:
                long e = zhf.h(e40Var.a).e();
                int i = zhf.w0;
                int i2 = e40Var.a;
                if (i != i2) {
                    e40Var.y2.P0(i2);
                }
                if (z77Var.j1() < 0) {
                    if (z77Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) z77Var.I0();
                        t = null;
                    }
                    wx5Var.v();
                    os2.v(null, 2131753863, new j41((FrameLayout) e40Var.b, e40Var.K0), R.raw.saved_messages, 36);
                    break;
                } else {
                    t = zo6.t(z77Var);
                    tL_document = null;
                }
                int i3 = e40Var.a;
                if (t != null) {
                    hba.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    hba B = hba.B(i3);
                    fba f = fba.f(tL_document, null, z77Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, e40Var.o2, false);
                    e = e;
                    B.q0(f);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    j41.b0(R).Q(R.raw.forward, 36, e == zhf.h(e40Var.a).e() ? rf6.M0(2131750378, null) : e > 0 ? rf6.a0(null, null, 2131750377, nth.s(e)) : rf6.a0(null, null, 2131750382, nth.s(e))).j();
                }
                wx5Var.v();
                os2.v(null, 2131753863, new j41((FrameLayout) e40Var.b, e40Var.K0), R.raw.saved_messages, 36);
            case 2:
                e40Var.F0(z77Var);
                wx5Var.v();
                break;
            case 3:
                wx5Var.v();
                e40Var.B0(z77Var);
                break;
            case 4:
                wx5Var.v();
                e40Var.L0(z77Var);
                break;
            case 5:
                e40Var.H0(z77Var, false, new a30(e40Var, z77Var, wx5Var, (byte) 8), false);
                break;
            case 6:
                wx5Var.v();
                e40Var.B0(z77Var);
                break;
            case 7:
                wx5Var.v();
                e40Var.L0(z77Var);
                break;
            default:
                bg7 bg7Var = e40Var.o2;
                TLRPC.Document a = bg7Var.a();
                bg7Var.c.remove(z77Var);
                if (bg7Var.a() != a) {
                    bg7Var.e();
                }
                e40Var.p2.remove(z77Var);
                e40Var.s1.f();
                wx5Var.v();
                e40Var.K0(false);
                os2.v(null, 2131753865, new j41((FrameLayout) e40Var.b, e40Var.K0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ a30(e40 e40Var, z77 z77Var, wx5 wx5Var, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = z77Var;
        this.d = wx5Var;
    }
}
