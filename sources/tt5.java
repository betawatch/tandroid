// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ tt5(ut5 ut5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ut5 ut5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ut5Var.h.u;
                String str = ut5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new tt5(ut5Var, j, j2, (byte) 1));
                break;
            default:
                nt5 nt5Var = this.b.a;
                ex7.f(nt5Var.o).k(ex7.Z1, nt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
