// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ pt5(qt5 qt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qt5 qt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = qt5Var.i.u;
                String str = qt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new pt5(qt5Var, j, j2, (byte) 1));
                break;
            default:
                qt5 qt5Var2 = this.b;
                ex7.f(qt5Var2.h).k(ex7.Z1, qt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
