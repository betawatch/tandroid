// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class os5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ os5(ps5 ps5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ps5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ps5 ps5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ps5Var.h.u;
                String str = ps5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                am.f3(new os5(ps5Var, j, j2, (byte) 1));
                break;
            default:
                is5 is5Var = this.b.a;
                ru7.f(is5Var.o).k(ru7.Z1, is5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
