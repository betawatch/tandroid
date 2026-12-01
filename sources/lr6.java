// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lr6(nr6 nr6Var, int i, byte b) {
        this.a = b;
        this.b = nr6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nr6 nr6Var = this.b;
        switch (b) {
            case 0:
                try {
                    nr6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                try {
                    nr6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    nr6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            default:
                try {
                    nr6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
        }
    }
}
