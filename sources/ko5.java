// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ko5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ko5(lo5 lo5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = lo5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lo5 lo5Var = this.b;
                ConcurrentHashMap concurrentHashMap = lo5Var.i.u;
                String str = lo5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pm.h3(new ko5(lo5Var, j, j2, (byte) 1));
                break;
            default:
                lo5 lo5Var2 = this.b;
                jq7.f(lo5Var2.h).k(jq7.Z1, lo5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
