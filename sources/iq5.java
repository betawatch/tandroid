// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class iq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ iq5(jq5 jq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = jq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jq5 jq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = jq5Var.i.u;
                String str = jq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pm.h3(new iq5(jq5Var, j, j2, (byte) 1));
                break;
            default:
                jq5 jq5Var2 = this.b;
                ws7.f(jq5Var2.h).k(ws7.Z1, jq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
