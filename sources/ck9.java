// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ck9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;
    public final /* synthetic */ fa9 c;

    public /* synthetic */ ck9(hl9 hl9Var, fa9 fa9Var, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = fa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fa9 fa9Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.setItemAnimator(fa9Var);
                break;
            case 1:
                hl9Var.setItemAnimator(fa9Var);
                break;
            default:
                hl9Var.setItemAnimator(fa9Var);
                break;
        }
    }
}
