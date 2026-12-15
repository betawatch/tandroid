// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m77 b;

    public /* synthetic */ d77(m77 m77Var, byte b) {
        this.a = b;
        this.b = m77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m77 m77Var = this.b;
        switch (b) {
            case 0:
                m77Var.e();
                break;
            case 1:
                m77.k(m77Var.q, true, true);
                break;
            default:
                m77Var.e();
                break;
        }
    }
}
