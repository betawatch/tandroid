// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class iz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ iz5(jz5 jz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = jz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jz5 jz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = jz5Var.i.u;
                String str = jz5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new iz5(jz5Var, j, j2, (byte) 1));
                break;
            default:
                jz5 jz5Var2 = this.b;
                v28.f(jz5Var2.h).k(v28.Z1, jz5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
