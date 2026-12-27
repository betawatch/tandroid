// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ bz5(cz5 cz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cz5 cz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = cz5Var.i.u;
                String str = cz5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                an.h3(new bz5(cz5Var, j, j2, (byte) 1));
                break;
            default:
                cz5 cz5Var2 = this.b;
                q28.f(cz5Var2.h).k(q28.Z1, cz5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
