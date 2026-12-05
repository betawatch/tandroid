// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ar5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ar5(br5 br5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = br5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                br5 br5Var = this.b;
                ConcurrentHashMap concurrentHashMap = br5Var.i.u;
                String str = br5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new ar5(br5Var, j, j2, (byte) 1));
                break;
            default:
                br5 br5Var2 = this.b;
                rt7.f(br5Var2.h).k(rt7.Z1, br5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
