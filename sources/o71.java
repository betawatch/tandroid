// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ fu c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ p71 e;

    public /* synthetic */ o71(boolean[] zArr, fu fuVar, long[] jArr, p71 p71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = fuVar;
        this.d = jArr;
        this.e = p71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pl.e3(new o71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                p71 p71Var = this.e;
                if (j <= 0) {
                    p71Var.dismiss();
                    break;
                } else {
                    pl.f3(new ts0(p71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
