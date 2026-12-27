// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ pe1(qe1 qe1Var, boolean z, byte b) {
        this.a = b;
        this.b = qe1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qe1 qe1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    qe1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    qe1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
