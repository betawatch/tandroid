// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ fs6(qu6 qu6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = qu6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                qu6Var.x0[z ? 1 : 0] = false;
                qu6Var.y0[z ? 1 : 0] = true;
                qu6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
