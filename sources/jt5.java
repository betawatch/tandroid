// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class jt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ jt5(kt5 kt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = kt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kt5 kt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = kt5Var.h.u;
                String str = kt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new jt5(kt5Var, j, j2, (byte) 1));
                break;
            default:
                dt5 dt5Var = this.b.a;
                ov7.f(dt5Var.o).k(ov7.Z1, dt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
