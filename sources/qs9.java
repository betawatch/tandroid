// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at9 b;
    public final /* synthetic */ mu9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ qs9(at9 at9Var, mu9 mu9Var, long j, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = mu9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                at9Var.c.post(new qs9(at9Var, this.c, this.d, (byte) 1));
                break;
            default:
                at9 at9Var2 = this.b;
                mu9 mu9Var = this.c;
                long j = this.d;
                if (at9Var2.U && at9Var2.F == mu9Var) {
                    at9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + at9.x(j));
                    tu9 tu9Var = (tu9) at9Var2.k.b;
                    Handler handler = tu9Var.i;
                    do4 do4Var = tu9Var.d;
                    Objects.requireNonNull(do4Var);
                    handler.post(new n99(do4Var, (byte) 22));
                    break;
                }
                break;
        }
    }
}
