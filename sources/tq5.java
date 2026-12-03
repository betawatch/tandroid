// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ tq5(uq5 uq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = uq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uq5 uq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = uq5Var.i.u;
                String str = uq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new tq5(uq5Var, j, j2, (byte) 1));
                break;
            default:
                uq5 uq5Var2 = this.b;
                es7.f(uq5Var2.h).k(es7.X1, uq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
