// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xfa c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ r91 e;

    public /* synthetic */ q91(boolean[] zArr, xfa xfaVar, long[] jArr, r91 r91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = xfaVar;
        this.d = jArr;
        this.e = r91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new q91(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                r91 r91Var = this.e;
                if (j <= 0) {
                    r91Var.dismiss();
                    break;
                } else {
                    cn.h3(new pu0(r91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
