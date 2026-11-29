// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl3 b;

    public /* synthetic */ ol3(tl3 tl3Var, byte b) {
        this.a = b;
        this.b = tl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tl3 tl3Var = this.b;
        switch (b) {
            case 0:
                tl3Var.X(false);
                break;
            default:
                tl3Var.O(true);
                break;
        }
    }
}
