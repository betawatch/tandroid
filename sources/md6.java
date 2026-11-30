// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class md6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ md6(xd6 xd6Var, int i, byte b) {
        this.a = b;
        this.b = xd6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                xd6Var.P = false;
                xd6Var.j(i);
                break;
            case 1:
                xd6Var.P = false;
                xd6Var.j(i);
                break;
            case 2:
                xd6Var.Z0(i, null, true, null);
                break;
            default:
                xd6Var.Z0(i, null, true, null);
                break;
        }
    }
}
