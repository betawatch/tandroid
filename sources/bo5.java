// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class bo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ bo5(co5 co5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = co5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                co5 co5Var = this.b;
                ConcurrentHashMap concurrentHashMap = co5Var.h.u;
                String str = co5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new bo5(co5Var, j, j2, (byte) 1));
                break;
            default:
                vn5 vn5Var = this.b.a;
                ep7.f(vn5Var.o).k(ep7.X1, vn5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
