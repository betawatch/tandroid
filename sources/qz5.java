// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ qz5(rz5 rz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = rz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rz5 rz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = rz5Var.h.u;
                String str = rz5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new qz5(rz5Var, j, j2, (byte) 1));
                break;
            default:
                kz5 kz5Var = this.b.a;
                j38.f(kz5Var.o).k(j38.Z1, kz5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                break;
        }
    }
}
