// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ fy5(gy5 gy5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gy5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gy5 gy5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gy5Var.i.u;
                String str = gy5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cm.f3(new fy5(gy5Var, j, j2, (byte) 1));
                break;
            default:
                gy5 gy5Var2 = this.b;
                v18.f(gy5Var2.h).k(v18.Z1, gy5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
