// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ pga c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ n91 e;

    public /* synthetic */ m91(boolean[] zArr, pga pgaVar, long[] jArr, n91 n91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = pgaVar;
        this.d = jArr;
        this.e = n91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new m91(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                n91 n91Var = this.e;
                if (j <= 0) {
                    n91Var.dismiss();
                    break;
                } else {
                    an.i3(new lu0(n91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
