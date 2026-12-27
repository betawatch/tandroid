// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ w66 d;

    public /* synthetic */ u30(y40 y40Var, w66 w66Var, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.d = w66Var;
        this.c = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList s;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        w66 w66Var = this.d;
        hh7 hh7Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y40Var.H0(hh7Var, true, new t30(y40Var, w66Var, (byte) 4), false);
                break;
            case 1:
                long e = aee.h(y40Var.a).e();
                int i = aee.w0;
                int i2 = y40Var.a;
                if (i != i2) {
                    y40Var.y2.P0(i2);
                }
                if (hh7Var.i1() < 0) {
                    if (hh7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) hh7Var.I0();
                        s = null;
                    }
                    w66Var.v();
                    rw2.v(null, 2131753863, new w51((FrameLayout) y40Var.b, y40Var.K0), R.raw.saved_messages, 36);
                    break;
                } else {
                    s = cz6.s(hh7Var);
                    tL_document = null;
                }
                int i3 = y40Var.a;
                if (s != null) {
                    xoa.B(i3).p0(s, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    xoa B = xoa.B(i3);
                    voa e2 = voa.e(tL_document, null, hh7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, y40Var.o2, false);
                    e = e;
                    B.q0(e2);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    w51.b0(R).Q(R.raw.forward, 36, e == aee.h(y40Var.a).e() ? oo6.M0(2131750378, null) : e > 0 ? oo6.a0(null, null, 2131750377, cm3.s(e)) : oo6.a0(null, null, 2131750382, cm3.s(e))).j();
                }
                w66Var.v();
                rw2.v(null, 2131753863, new w51((FrameLayout) y40Var.b, y40Var.K0), R.raw.saved_messages, 36);
            case 2:
                y40Var.G0(hh7Var);
                w66Var.v();
                break;
            case 3:
                w66Var.v();
                y40Var.C0(hh7Var);
                break;
            case 4:
                w66Var.v();
                y40Var.L0(hh7Var);
                break;
            case 5:
                y40Var.H0(hh7Var, false, new u30(y40Var, hh7Var, w66Var, (byte) 8), false);
                break;
            case 6:
                w66Var.v();
                y40Var.C0(hh7Var);
                break;
            case 7:
                w66Var.v();
                y40Var.L0(hh7Var);
                break;
            default:
                rp7 rp7Var = y40Var.o2;
                TLRPC.Document a = rp7Var.a();
                rp7Var.c.remove(hh7Var);
                if (rp7Var.a() != a) {
                    rp7Var.e();
                }
                y40Var.p2.remove(hh7Var);
                y40Var.s1.f();
                w66Var.v();
                y40Var.K0(false);
                rw2.v(null, 2131753865, new w51((FrameLayout) y40Var.b, y40Var.K0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ u30(y40 y40Var, hh7 hh7Var, w66 w66Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = hh7Var;
        this.d = w66Var;
    }
}
