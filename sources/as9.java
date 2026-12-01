// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class as9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks9 b;
    public final /* synthetic */ wt9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ as9(ks9 ks9Var, wt9 wt9Var, long j, byte b) {
        this.a = b;
        this.b = ks9Var;
        this.c = wt9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ks9 ks9Var = this.b;
                ks9Var.c.post(new as9(ks9Var, this.c, this.d, (byte) 1));
                break;
            default:
                ks9 ks9Var2 = this.b;
                wt9 wt9Var = this.c;
                long j = this.d;
                if (ks9Var2.U && ks9Var2.F == wt9Var) {
                    ks9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + ks9.x(j));
                    du9 du9Var = (du9) ks9Var2.k.b;
                    Handler handler = du9Var.i;
                    th4 th4Var = du9Var.d;
                    Objects.requireNonNull(th4Var);
                    handler.post(new v89(th4Var, (byte) 22));
                    break;
                }
                break;
        }
    }
}
