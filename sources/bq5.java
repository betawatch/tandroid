// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class bq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ bq5(cq5 cq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cq5 cq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = cq5Var.h.u;
                String str = cq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new bq5(cq5Var, j, j2, (byte) 1));
                break;
            default:
                vp5 vp5Var = this.b.a;
                or7.f(vp5Var.o).k(or7.X1, vp5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
