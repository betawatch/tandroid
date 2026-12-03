// default package

import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class os9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs9 b;

    public /* synthetic */ os9(zs9 zs9Var, byte b) {
        this.a = b;
        this.b = zs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        it9 it9Var;
        ct9 ct9Var;
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        zs9 zs9Var = this.b;
        switch (b) {
            case 0:
                zs9Var.U = false;
                zs9Var.f();
                ct9 ct9Var2 = zs9Var.w;
                if (ct9Var2 != null) {
                    long p = ct9Var2.p();
                    it9 it9Var2 = zs9Var.v;
                    if (it9Var2 != null && p != Long.MAX_VALUE) {
                        it9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = it9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(it9Var2.y0);
                        }
                    }
                }
                zs9Var.j();
                ct9 ct9Var3 = zs9Var.w;
                if (ct9Var3 != null) {
                    ct9Var3.u();
                    zs9Var.w = null;
                }
                zs9Var.Y = false;
                su9 su9Var = (su9) zs9Var.k.b;
                su9Var.i.post(new du9(su9Var, (byte) 3));
                return;
            case 1:
                zs9Var.G();
                return;
            case 2:
                zs9Var.q();
                return;
            case 3:
                int w = zs9Var.w();
                if (w == zs9Var.B0 || (it9Var = zs9Var.v) == null) {
                    return;
                }
                zs9Var.B0 = w;
                it9Var.s0 = w;
                Handler handler2 = it9Var.u;
                if (it9Var.r0 && handler2 != null) {
                    handler2.post(new mi7((Object) it9Var, w, (byte) 16));
                }
                zs9Var.j.b("display rotation applied: degrees=" + w);
                return;
            case 4:
                zs9Var.a0();
                return;
            case 5:
                Handler handler3 = zs9Var.n;
                if (handler3 != null) {
                    handler3.post(new os9(zs9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (!zs9Var.U || zs9Var.z == null || (ct9Var = zs9Var.w) == null) {
                    return;
                }
                synchronized (ct9Var) {
                    z = ct9Var.E;
                }
                if (z) {
                    return;
                }
                try {
                    ct9 ct9Var4 = zs9Var.w;
                    zs9Var.x = ct9Var4;
                    Handler handler4 = zs9Var.n;
                    if (handler4 != null) {
                        handler4.removeCallbacks(zs9Var.k1);
                        handler4.postDelayed(zs9Var.k1, 3000L);
                    }
                    ct9Var4.t(new rs9(zs9Var, ct9Var4, b2), new rs9(zs9Var, ct9Var4, (byte) 1));
                    zs9Var.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + zs9.x(zs9Var.C0));
                    return;
                } catch (RuntimeException e) {
                    zs9Var.f();
                    zs9Var.M(e);
                    return;
                }
            case 7:
                ct9 ct9Var5 = zs9Var.x;
                if (!zs9Var.U || zs9Var.Y || ct9Var5 == null || zs9Var.w != ct9Var5) {
                    return;
                }
                zs9Var.x = null;
                zs9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                return;
            default:
                if (!zs9Var.k0 || zs9Var.M <= 0.0f) {
                    zs9Var.a();
                    return;
                } else {
                    if (!zs9Var.U || zs9Var.V || zs9Var.z == null || !zs9Var.l0) {
                        return;
                    }
                    zs9Var.v("zoom requested", null, 5);
                    return;
                }
        }
    }
}
