// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class sq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ sq5(tq5 tq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = tq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                tq5 tq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = tq5Var.i.u;
                String str = tq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new sq5(tq5Var, j, j2, (byte) 1));
                break;
            default:
                tq5 tq5Var2 = this.b;
                es7.f(tq5Var2.h).k(es7.X1, tq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
