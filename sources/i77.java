// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j77 b;

    public /* synthetic */ i77(j77 j77Var, byte b) {
        this.a = b;
        this.b = j77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j77 j77Var = this.b;
        switch (b) {
            case 0:
                if (j77Var.W != -1) {
                    op7.f(j77Var.Y.d0.x).j(j77Var.W);
                    j77Var.W = -1;
                    break;
                }
                break;
            case 1:
                j77Var.Y.i();
                break;
            default:
                if (j77Var.W != -1) {
                    op7.f(j77Var.Y.d0.x).j(j77Var.W);
                    j77Var.W = -1;
                    break;
                }
                break;
        }
    }
}
