// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class i81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ p8a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ j81 e;

    public /* synthetic */ i81(boolean[] zArr, p8a p8aVar, long[] jArr, j81 j81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p8aVar;
        this.d = jArr;
        this.e = j81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new i81(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                j81 j81Var = this.e;
                if (j <= 0) {
                    j81Var.dismiss();
                    break;
                } else {
                    nm.i3(new nt0(j81Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
