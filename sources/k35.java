// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m35 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ k35(m35 m35Var, boolean z, byte b) {
        this.a = b;
        this.b = m35Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        m35 m35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m35Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    m35Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
