// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
