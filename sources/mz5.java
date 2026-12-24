// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                ConcurrentHashMap concurrentHashMap = nz5Var.i.u;
                String str = nz5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new mz5(nz5Var, j, j2, (byte) 1));
                break;
            default:
                nz5 nz5Var2 = this.b;
                j38.f(nz5Var2.h).k(j38.Z1, nz5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
