// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class to5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ to5(uo5 uo5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = uo5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uo5 uo5Var = this.b;
                ConcurrentHashMap concurrentHashMap = uo5Var.i.u;
                String str = uo5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hm.c3(new to5(uo5Var, j, j2, (byte) 1));
                break;
            default:
                uo5 uo5Var2 = this.b;
                op7.f(uo5Var2.h).k(op7.X1, uo5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
