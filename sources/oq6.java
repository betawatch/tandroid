// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ oq6(qq6 qq6Var, int i, byte b) {
        this.a = b;
        this.b = qq6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qq6 qq6Var = this.b;
        switch (b) {
            case 0:
                try {
                    qq6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                try {
                    qq6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    qq6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            default:
                try {
                    qq6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                }
        }
    }
}
