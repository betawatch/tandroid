// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ fz5(gz5 gz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gz5 gz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gz5Var.h.u;
                String str = gz5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                an.h3(new fz5(gz5Var, j, j2, (byte) 1));
                break;
            default:
                zy5 zy5Var = this.b.a;
                q28.f(zy5Var.o).k(q28.Z1, zy5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
