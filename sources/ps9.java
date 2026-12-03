// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ps9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs9 b;
    public final /* synthetic */ lu9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ ps9(zs9 zs9Var, lu9 lu9Var, long j, byte b) {
        this.a = b;
        this.b = zs9Var;
        this.c = lu9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zs9 zs9Var = this.b;
                zs9Var.c.post(new ps9(zs9Var, this.c, this.d, (byte) 1));
                break;
            default:
                zs9 zs9Var2 = this.b;
                lu9 lu9Var = this.c;
                long j = this.d;
                if (zs9Var2.U && zs9Var2.F == lu9Var) {
                    zs9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + zs9.x(j));
                    su9 su9Var = (su9) zs9Var2.k.b;
                    Handler handler = su9Var.i;
                    bo4 bo4Var = su9Var.d;
                    Objects.requireNonNull(bo4Var);
                    handler.post(new ta9(bo4Var, (byte) 21));
                    break;
                }
                break;
        }
    }
}
