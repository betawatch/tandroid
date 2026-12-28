// default package

import android.os.Handler;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov9 b;
    public final /* synthetic */ qv9 c;

    public /* synthetic */ hv9(ov9 ov9Var, qv9 qv9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
        this.c = qv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ew9 ew9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                ov9 ov9Var = this.b;
                qv9 qv9Var = this.c;
                ov9Var.getClass();
                hv9 hv9Var = new hv9(ov9Var, qv9Var, (byte) 3);
                Handler handler = ov9Var.n;
                if (handler != null) {
                    handler.post(hv9Var);
                    return;
                }
                return;
            case 1:
                ov9 ov9Var2 = this.b;
                qv9 qv9Var2 = this.c;
                ov9Var2.getClass();
                hv9 hv9Var2 = new hv9(ov9Var2, qv9Var2, b);
                Handler handler2 = ov9Var2.n;
                if (handler2 != null) {
                    handler2.post(hv9Var2);
                    return;
                }
                return;
            case 2:
                ov9 ov9Var3 = this.b;
                qv9 qv9Var3 = this.c;
                if (ov9Var3.V && !ov9Var3.Z && ov9Var3.w == qv9Var3) {
                    ov9Var3.f();
                    if (ov9Var3.i0 == 0) {
                        ov9Var3.i0 = qv9Var3.f;
                    }
                    ov9Var3.j.b("common A/V start completed: segmentElapsedMs=" + ov9.y(ov9Var3.G0));
                    ox9 ox9Var = (ox9) ov9Var3.k.b;
                    ox9Var.i.post(new ax9(ox9Var, b));
                    return;
                }
                return;
            default:
                ov9 ov9Var4 = this.b;
                qv9 qv9Var4 = this.c;
                if (!ov9Var4.V || ov9Var4.Z || ov9Var4.w != qv9Var4 || ov9Var4.z == null || (ew9Var = ov9Var4.v) == null) {
                    return;
                }
                try {
                    long j = qv9Var4.G;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    ew9Var.z = j;
                    ew9Var.t0 = -1L;
                    ew9Var.u0 = 0L;
                    ew9Var.v0 = -1L;
                    ew9Var.A = Long.MAX_VALUE;
                    ew9Var.Y0 = true;
                    ov9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + ov9.y(ov9Var4.G0));
                    return;
                } catch (RuntimeException e) {
                    ov9Var4.f();
                    ov9Var4.R(e);
                    return;
                }
        }
    }
}
