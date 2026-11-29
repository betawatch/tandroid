// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class fq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fq6(hq6 hq6Var, int i, byte b) {
        this.a = b;
        this.b = hq6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hq6 hq6Var = this.b;
        switch (b) {
            case 0:
                try {
                    hq6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                try {
                    hq6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    hq6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            default:
                try {
                    hq6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
        }
    }
}
