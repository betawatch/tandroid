// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n77 b;

    public /* synthetic */ e77(n77 n77Var, byte b) {
        this.a = b;
        this.b = n77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n77 n77Var = this.b;
        switch (b) {
            case 0:
                boolean z = n77Var.d0.d.r;
                fv fvVar = n77Var.f;
                if (!z) {
                    fvVar.z0(fvVar.computeVerticalScrollRange() - (fvVar.computeVerticalScrollExtent() + fvVar.computeVerticalScrollOffset()), op7.Y3, fc2.V);
                    break;
                } else {
                    fvVar.z0(-fvVar.computeVerticalScrollOffset(), op7.Y3, fc2.V);
                    break;
                }
            default:
                n77Var.g(true, false);
                break;
        }
    }
}
