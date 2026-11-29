// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ uc1(vc1 vc1Var, boolean z, byte b) {
        this.a = b;
        this.b = vc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        vc1 vc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    vc1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    vc1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
