// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class mz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ mz5(nz5 nz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nz5 nz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = nz5Var.h.u;
                String str = nz5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new mz5(nz5Var, j, j2, (byte) 1));
                break;
            default:
                gz5 gz5Var = this.b.a;
                v28.f(gz5Var.o).k(v28.Z1, gz5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
