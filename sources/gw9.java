// default package

import android.os.Handler;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;
    public final /* synthetic */ qw9 c;

    public /* synthetic */ gw9(nw9 nw9Var, qw9 qw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
        this.c = qw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ww9 ww9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                nw9 nw9Var = this.b;
                qw9 qw9Var = this.c;
                nw9Var.getClass();
                gw9 gw9Var = new gw9(nw9Var, qw9Var, (byte) 3);
                Handler handler = nw9Var.n;
                if (handler != null) {
                    handler.post(gw9Var);
                    return;
                }
                return;
            case 1:
                nw9 nw9Var2 = this.b;
                qw9 qw9Var2 = this.c;
                nw9Var2.getClass();
                gw9 gw9Var2 = new gw9(nw9Var2, qw9Var2, b);
                Handler handler2 = nw9Var2.n;
                if (handler2 != null) {
                    handler2.post(gw9Var2);
                    return;
                }
                return;
            case 2:
                nw9 nw9Var3 = this.b;
                qw9 qw9Var3 = this.c;
                if (nw9Var3.U && !nw9Var3.Y && nw9Var3.w == qw9Var3) {
                    nw9Var3.f();
                    if (nw9Var3.h0 == 0) {
                        nw9Var3.h0 = qw9Var3.e;
                    }
                    nw9Var3.j.b("common A/V start completed: segmentElapsedMs=" + nw9.y(nw9Var3.E0));
                    gy9 gy9Var = (gy9) nw9Var3.k.b;
                    gy9Var.i.post(new rx9(gy9Var, b));
                    return;
                }
                return;
            default:
                nw9 nw9Var4 = this.b;
                qw9 qw9Var4 = this.c;
                if (!nw9Var4.U || nw9Var4.Y || nw9Var4.w != qw9Var4 || nw9Var4.z == null || (ww9Var = nw9Var4.v) == null) {
                    return;
                }
                try {
                    long j = qw9Var4.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    ww9Var.p = j;
                    ww9Var.Q = -1L;
                    ww9Var.R = 0L;
                    ww9Var.S = -1L;
                    ww9Var.q = Long.MAX_VALUE;
                    ww9Var.t0 = true;
                    nw9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + nw9.y(nw9Var4.E0));
                    return;
                } catch (RuntimeException e) {
                    nw9Var4.f();
                    nw9Var4.N(e);
                    return;
                }
        }
    }
}
