// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class it5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ it5(jt5 jt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = jt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jt5 jt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = jt5Var.i.u;
                String str = jt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new it5(jt5Var, j, j2, (byte) 1));
                break;
            default:
                jt5 jt5Var2 = this.b;
                sv7.f(jt5Var2.h).k(sv7.Z1, jt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
