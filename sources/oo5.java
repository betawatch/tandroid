// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ oo5(po5 po5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = po5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                po5 po5Var = this.b;
                ConcurrentHashMap concurrentHashMap = po5Var.h.u;
                String str = po5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pm.h3(new oo5(po5Var, j, j2, (byte) 1));
                break;
            default:
                io5 io5Var = this.b.a;
                jq7.f(io5Var.o).k(jq7.Z1, io5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
