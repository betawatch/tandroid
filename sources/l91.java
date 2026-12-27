// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qfa c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ m91 e;

    public /* synthetic */ l91(boolean[] zArr, qfa qfaVar, long[] jArr, m91 m91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = qfaVar;
        this.d = jArr;
        this.e = m91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new l91(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                m91 m91Var = this.e;
                if (j <= 0) {
                    m91Var.dismiss();
                    break;
                } else {
                    an.i3(new lu0(m91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
