// default package

import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;
    public final /* synthetic */ sw9 c;

    public /* synthetic */ iw9(pw9 pw9Var, sw9 sw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
        this.c = sw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yw9 yw9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                pw9 pw9Var = this.b;
                sw9 sw9Var = this.c;
                pw9Var.getClass();
                iw9 iw9Var = new iw9(pw9Var, sw9Var, (byte) 3);
                Handler handler = pw9Var.n;
                if (handler != null) {
                    handler.post(iw9Var);
                    return;
                }
                return;
            case 1:
                pw9 pw9Var2 = this.b;
                sw9 sw9Var2 = this.c;
                pw9Var2.getClass();
                iw9 iw9Var2 = new iw9(pw9Var2, sw9Var2, b);
                Handler handler2 = pw9Var2.n;
                if (handler2 != null) {
                    handler2.post(iw9Var2);
                    return;
                }
                return;
            case 2:
                pw9 pw9Var3 = this.b;
                sw9 sw9Var3 = this.c;
                if (pw9Var3.U && !pw9Var3.Y && pw9Var3.w == sw9Var3) {
                    pw9Var3.f();
                    if (pw9Var3.h0 == 0) {
                        pw9Var3.h0 = sw9Var3.e;
                    }
                    pw9Var3.j.b("common A/V start completed: segmentElapsedMs=" + pw9.y(pw9Var3.E0));
                    iy9 iy9Var = (iy9) pw9Var3.k.b;
                    iy9Var.i.post(new tx9(iy9Var, b));
                    return;
                }
                return;
            default:
                pw9 pw9Var4 = this.b;
                sw9 sw9Var4 = this.c;
                if (!pw9Var4.U || pw9Var4.Y || pw9Var4.w != sw9Var4 || pw9Var4.z == null || (yw9Var = pw9Var4.v) == null) {
                    return;
                }
                try {
                    long j = sw9Var4.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    yw9Var.p = j;
                    yw9Var.Q = -1L;
                    yw9Var.R = 0L;
                    yw9Var.S = -1L;
                    yw9Var.q = Long.MAX_VALUE;
                    yw9Var.t0 = true;
                    pw9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + pw9.y(pw9Var4.E0));
                    return;
                } catch (RuntimeException e) {
                    pw9Var4.f();
                    pw9Var4.N(e);
                    return;
                }
        }
    }
}
