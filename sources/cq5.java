// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ cq5(dq5 dq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = dq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                dq5 dq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = dq5Var.h.u;
                String str = dq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new cq5(dq5Var, j, j2, (byte) 1));
                break;
            default:
                wp5 wp5Var = this.b.a;
                nr7.f(wp5Var.o).k(nr7.X1, wp5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
