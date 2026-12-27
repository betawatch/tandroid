// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ hz5(iz5 iz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = iz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                iz5 iz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = iz5Var.h.u;
                String str = iz5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                an.h3(new hz5(iz5Var, j, j2, (byte) 1));
                break;
            default:
                bz5 bz5Var = this.b.a;
                e38.f(bz5Var.o).k(e38.Z1, bz5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
