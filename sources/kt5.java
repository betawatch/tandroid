// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ kt5(lt5 lt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = lt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lt5 lt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = lt5Var.i.u;
                String str = lt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new kt5(lt5Var, j, j2, (byte) 1));
                break;
            default:
                lt5 lt5Var2 = this.b;
                uv7.f(lt5Var2.h).k(uv7.Z1, lt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
