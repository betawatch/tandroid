// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;
    public final /* synthetic */ zx9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ ew9(nw9 nw9Var, zx9 zx9Var, long j, byte b) {
        this.a = b;
        this.b = nw9Var;
        this.c = zx9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nw9 nw9Var = this.b;
                nw9Var.c.post(new ew9(nw9Var, this.c, this.d, (byte) 1));
                break;
            default:
                nw9 nw9Var2 = this.b;
                zx9 zx9Var = this.c;
                long j = this.d;
                if (nw9Var2.U && nw9Var2.F == zx9Var) {
                    nw9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + nw9.y(j));
                    gy9 gy9Var = (gy9) nw9Var2.k.b;
                    Handler handler = gy9Var.i;
                    xl4 xl4Var = gy9Var.d;
                    Objects.requireNonNull(xl4Var);
                    handler.post(new jv9(xl4Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
