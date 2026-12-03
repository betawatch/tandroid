// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gs6(is6 is6Var, int i, byte b) {
        this.a = b;
        this.b = is6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        is6 is6Var = this.b;
        switch (b) {
            case 0:
                try {
                    is6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                try {
                    is6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    is6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                try {
                    is6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
        }
    }
}
