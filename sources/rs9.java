// default package

import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs9 b;
    public final /* synthetic */ ct9 c;

    public /* synthetic */ rs9(zs9 zs9Var, ct9 ct9Var, byte b) {
        this.a = b;
        this.b = zs9Var;
        this.c = ct9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        it9 it9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                zs9 zs9Var = this.b;
                rs9 rs9Var = new rs9(zs9Var, this.c, (byte) 3);
                Handler handler = zs9Var.n;
                if (handler != null) {
                    handler.post(rs9Var);
                    return;
                }
                return;
            case 1:
                zs9 zs9Var2 = this.b;
                rs9 rs9Var2 = new rs9(zs9Var2, this.c, b);
                Handler handler2 = zs9Var2.n;
                if (handler2 != null) {
                    handler2.post(rs9Var2);
                    return;
                }
                return;
            case 2:
                zs9 zs9Var3 = this.b;
                ct9 ct9Var = this.c;
                if (zs9Var3.U && !zs9Var3.Y && zs9Var3.w == ct9Var) {
                    zs9Var3.f();
                    if (zs9Var3.f0 == 0) {
                        zs9Var3.f0 = ct9Var.e;
                    }
                    zs9Var3.j.b("common A/V start completed: segmentElapsedMs=" + zs9.x(zs9Var3.C0));
                    su9 su9Var = (su9) zs9Var3.k.b;
                    su9Var.i.post(new du9(su9Var, b));
                    return;
                }
                return;
            default:
                zs9 zs9Var4 = this.b;
                ct9 ct9Var2 = this.c;
                if (!zs9Var4.U || zs9Var4.Y || zs9Var4.w != ct9Var2 || zs9Var4.z == null || (it9Var = zs9Var4.v) == null) {
                    return;
                }
                try {
                    long j = ct9Var2.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    it9Var.p = j;
                    it9Var.Q = -1L;
                    it9Var.R = 0L;
                    it9Var.S = -1L;
                    it9Var.q = Long.MAX_VALUE;
                    it9Var.t0 = true;
                    zs9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + zs9.x(zs9Var4.C0));
                    return;
                } catch (RuntimeException e) {
                    zs9Var4.f();
                    zs9Var4.M(e);
                    return;
                }
        }
    }
}
