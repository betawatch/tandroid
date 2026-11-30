// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class lp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lp6(np6 np6Var, int i, byte b) {
        this.a = b;
        this.b = np6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        np6 np6Var = this.b;
        switch (b) {
            case 0:
                try {
                    np6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                try {
                    np6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    np6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            default:
                try {
                    np6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
        }
    }
}
