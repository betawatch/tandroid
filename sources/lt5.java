// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ lt5(mt5 mt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mt5 mt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = mt5Var.h.u;
                String str = mt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new lt5(mt5Var, j, j2, (byte) 1));
                break;
            default:
                ft5 ft5Var = this.b.a;
                rv7.f(ft5Var.o).k(rv7.Z1, ft5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
