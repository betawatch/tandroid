// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ hr5(ir5 ir5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ir5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ir5 ir5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ir5Var.i.u;
                String str = ir5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ul.e3(new hr5(ir5Var, j, j2, (byte) 1));
                break;
            default:
                ir5 ir5Var2 = this.b;
                yt7.f(ir5Var2.h).k(yt7.Z1, ir5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
