// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ jy5(ky5 ky5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ky5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ky5 ky5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ky5Var.h.u;
                String str = ky5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cm.f3(new jy5(ky5Var, j, j2, (byte) 1));
                break;
            default:
                dy5 dy5Var = this.b.a;
                v18.f(dy5Var.o).k(v18.Z1, dy5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
