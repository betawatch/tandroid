// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class by9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ vz9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ by9(ky9 ky9Var, vz9 vz9Var, long j, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = vz9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ky9 ky9Var = this.b;
                ky9Var.c.post(new by9(ky9Var, this.c, this.d, (byte) 1));
                break;
            default:
                ky9 ky9Var2 = this.b;
                vz9 vz9Var = this.c;
                long j = this.d;
                if (ky9Var2.U && ky9Var2.F == vz9Var) {
                    ky9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ky9.y(j));
                    c0a c0aVar = (c0a) ky9Var2.k.b;
                    Handler handler = c0aVar.i;
                    pr4 pr4Var = c0aVar.d;
                    Objects.requireNonNull(pr4Var);
                    handler.post(new gx9(pr4Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
