// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ su c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ q71 e;

    public /* synthetic */ p71(boolean[] zArr, su suVar, long[] jArr, q71 q71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = suVar;
        this.d = jArr;
        this.e = q71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hm.c3(new p71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                q71 q71Var = this.e;
                if (j <= 0) {
                    q71Var.dismiss();
                    break;
                } else {
                    hm.d3(new vs0(q71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
