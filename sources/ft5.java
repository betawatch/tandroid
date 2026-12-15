// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ft5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ft5(gt5 gt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gt5 gt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gt5Var.i.u;
                String str = gt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ft5(gt5Var, j, j2, (byte) 1));
                break;
            default:
                gt5 gt5Var2 = this.b;
                ov7.f(gt5Var2.h).k(ov7.Z1, gt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
