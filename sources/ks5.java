// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ks5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ks5(ls5 ls5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ls5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ls5 ls5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ls5Var.i.u;
                String str = ls5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                am.f3(new ks5(ls5Var, j, j2, (byte) 1));
                break;
            default:
                ls5 ls5Var2 = this.b;
                ru7.f(ls5Var2.h).k(ru7.Z1, ls5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
