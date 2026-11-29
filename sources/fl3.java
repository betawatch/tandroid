// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml3 b;

    public /* synthetic */ fl3(ml3 ml3Var, byte b) {
        this.a = b;
        this.b = ml3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml3 ml3Var = this.b;
        switch (b) {
            case 0:
                for (al3 al3Var : ml3Var.S.f0) {
                    ((v66) al3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                ml3Var.K();
                break;
        }
    }
}
