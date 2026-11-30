// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ fp5(gp5 gp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gp5 gp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gp5Var.h.u;
                String str = gp5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hl.d3(new fp5(gp5Var, j, j2, (byte) 1));
                break;
            default:
                zo5 zo5Var = this.b.a;
                lq7.f(zo5Var.o).k(lq7.X1, zo5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
