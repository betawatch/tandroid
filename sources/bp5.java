// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ bp5(cp5 cp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cp5 cp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = cp5Var.i.u;
                String str = cp5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hl.d3(new bp5(cp5Var, j, j2, (byte) 1));
                break;
            default:
                cp5 cp5Var2 = this.b;
                lq7.f(cp5Var2.h).k(lq7.X1, cp5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
