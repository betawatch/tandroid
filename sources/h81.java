// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ u6a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ i81 e;

    public /* synthetic */ h81(boolean[] zArr, u6a u6aVar, long[] jArr, i81 i81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = u6aVar;
        this.d = jArr;
        this.e = i81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new h81(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                i81 i81Var = this.e;
                if (j <= 0) {
                    i81Var.dismiss();
                    break;
                } else {
                    nm.i3(new nt0(i81Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
