// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ku c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ u71 e;

    public /* synthetic */ t71(boolean[] zArr, ku kuVar, long[] jArr, u71 u71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = kuVar;
        this.d = jArr;
        this.e = u71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ul.e3(new t71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                u71 u71Var = this.e;
                if (j <= 0) {
                    u71Var.dismiss();
                    break;
                } else {
                    ul.f3(new ys0(u71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
