// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ j7a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ c81 e;

    public /* synthetic */ b81(boolean[] zArr, j7a j7aVar, long[] jArr, c81 c81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = j7aVar;
        this.d = jArr;
        this.e = c81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new b81(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                c81 c81Var = this.e;
                if (j <= 0) {
                    c81Var.dismiss();
                    break;
                } else {
                    bm.g3(new ct0(c81Var, (byte) 16), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
