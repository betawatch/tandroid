// default package

import android.os.Handler;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks9 b;
    public final /* synthetic */ ns9 c;

    public /* synthetic */ cs9(ks9 ks9Var, ns9 ns9Var, byte b) {
        this.a = b;
        this.b = ks9Var;
        this.c = ns9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ts9 ts9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                ks9 ks9Var = this.b;
                cs9 cs9Var = new cs9(ks9Var, this.c, (byte) 3);
                Handler handler = ks9Var.n;
                if (handler != null) {
                    handler.post(cs9Var);
                    return;
                }
                return;
            case 1:
                ks9 ks9Var2 = this.b;
                cs9 cs9Var2 = new cs9(ks9Var2, this.c, b);
                Handler handler2 = ks9Var2.n;
                if (handler2 != null) {
                    handler2.post(cs9Var2);
                    return;
                }
                return;
            case 2:
                ks9 ks9Var3 = this.b;
                ns9 ns9Var = this.c;
                if (ks9Var3.U && !ks9Var3.Y && ks9Var3.w == ns9Var) {
                    ks9Var3.f();
                    if (ks9Var3.f0 == 0) {
                        ks9Var3.f0 = ns9Var.e;
                    }
                    ks9Var3.j.b("common A/V start completed: segmentElapsedMs=" + ks9.x(ks9Var3.C0));
                    du9 du9Var = (du9) ks9Var3.k.b;
                    du9Var.i.post(new ot9(du9Var, b));
                    return;
                }
                return;
            default:
                ks9 ks9Var4 = this.b;
                ns9 ns9Var2 = this.c;
                if (!ks9Var4.U || ks9Var4.Y || ks9Var4.w != ns9Var2 || ks9Var4.z == null || (ts9Var = ks9Var4.v) == null) {
                    return;
                }
                try {
                    long j = ns9Var2.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    ts9Var.p = j;
                    ts9Var.Q = -1L;
                    ts9Var.R = 0L;
                    ts9Var.S = -1L;
                    ts9Var.q = Long.MAX_VALUE;
                    ts9Var.t0 = true;
                    ks9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + ks9.x(ks9Var4.C0));
                    return;
                } catch (RuntimeException e) {
                    ks9Var4.f();
                    ks9Var4.M(e);
                    return;
                }
        }
    }
}
