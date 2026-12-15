// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ot5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ot5(pt5 pt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = pt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pt5 pt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = pt5Var.h.u;
                String str = pt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ot5(pt5Var, j, j2, (byte) 1));
                break;
            default:
                it5 it5Var = this.b.a;
                uv7.f(it5Var.o).k(uv7.Z1, it5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
