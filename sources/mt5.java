// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ mt5(nt5 nt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nt5 nt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = nt5Var.h.u;
                String str = nt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new mt5(nt5Var, j, j2, (byte) 1));
                break;
            default:
                gt5 gt5Var = this.b.a;
                sv7.f(gt5Var.o).k(sv7.Z1, gt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
