// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ lr5(mr5 mr5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mr5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mr5 mr5Var = this.b;
                ConcurrentHashMap concurrentHashMap = mr5Var.h.u;
                String str = mr5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ul.e3(new lr5(mr5Var, j, j2, (byte) 1));
                break;
            default:
                fr5 fr5Var = this.b.a;
                yt7.f(fr5Var.o).k(yt7.Z1, fr5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
