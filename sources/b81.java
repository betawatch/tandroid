// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ p7a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ c81 e;

    public /* synthetic */ b81(boolean[] zArr, p7a p7aVar, long[] jArr, c81 c81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p7aVar;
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
