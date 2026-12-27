// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ez5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ dz5(ez5 ez5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ez5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ez5 ez5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ez5Var.i.u;
                String str = ez5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                an.h3(new dz5(ez5Var, j, j2, (byte) 1));
                break;
            default:
                ez5 ez5Var2 = this.b;
                e38.f(ez5Var2.h).k(e38.Z1, ez5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
