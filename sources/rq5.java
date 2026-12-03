// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class rq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ rq5(sq5 sq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = sq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sq5 sq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = sq5Var.i.u;
                String str = sq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new rq5(sq5Var, j, j2, (byte) 1));
                break;
            default:
                sq5 sq5Var2 = this.b;
                ds7.f(sq5Var2.h).k(ds7.X1, sq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
