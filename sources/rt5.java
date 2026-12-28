// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ rt5(st5 st5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = st5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                st5 st5Var = this.b;
                ConcurrentHashMap concurrentHashMap = st5Var.h.u;
                String str = st5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new rt5(st5Var, j, j2, (byte) 1));
                break;
            default:
                lt5 lt5Var = this.b.a;
                yv7.f(lt5Var.o).k(yv7.Z1, lt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
