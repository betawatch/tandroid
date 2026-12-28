// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ nt5(ot5 ot5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ot5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ot5 ot5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ot5Var.i.u;
                String str = ot5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new nt5(ot5Var, j, j2, (byte) 1));
                break;
            default:
                ot5 ot5Var2 = this.b;
                yv7.f(ot5Var2.h).k(yv7.Z1, ot5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
