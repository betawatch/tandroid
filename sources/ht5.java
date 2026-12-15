// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ht5(it5 it5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = it5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                it5 it5Var = this.b;
                ConcurrentHashMap concurrentHashMap = it5Var.i.u;
                String str = it5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ht5(it5Var, j, j2, (byte) 1));
                break;
            default:
                it5 it5Var2 = this.b;
                rv7.f(it5Var2.h).k(rv7.Z1, it5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
