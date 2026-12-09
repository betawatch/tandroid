// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ls5(ms5 ms5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ms5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ms5 ms5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ms5Var.i.u;
                String str = ms5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ls5(ms5Var, j, j2, (byte) 1));
                break;
            default:
                ms5 ms5Var2 = this.b;
                dv7.f(ms5Var2.h).k(dv7.Z1, ms5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
