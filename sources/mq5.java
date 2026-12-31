// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ mq5(nq5 nq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nq5 nq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = nq5Var.h.u;
                String str = nq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pm.h3(new mq5(nq5Var, j, j2, (byte) 1));
                break;
            default:
                gq5 gq5Var = this.b.a;
                ws7.f(gq5Var.o).k(ws7.Z1, gq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
