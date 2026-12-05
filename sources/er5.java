// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class er5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ er5(fr5 fr5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = fr5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fr5 fr5Var = this.b;
                ConcurrentHashMap concurrentHashMap = fr5Var.h.u;
                String str = fr5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new er5(fr5Var, j, j2, (byte) 1));
                break;
            default:
                yq5 yq5Var = this.b.a;
                rt7.f(yq5Var.o).k(rt7.Z1, yq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
