// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ey9 c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ r71 e;

    public /* synthetic */ q71(boolean[] zArr, ey9 ey9Var, long[] jArr, r71 r71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ey9Var;
        this.d = jArr;
        this.e = r71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new q71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                r71 r71Var = this.e;
                if (j <= 0) {
                    r71Var.dismiss();
                    break;
                } else {
                    pm.i3(new zs0(r71Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
