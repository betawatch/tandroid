// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ q15(az3 az3Var, int i, byte b) {
        this.a = b;
        this.b = az3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        az3 az3Var = this.b;
        switch (b) {
            case 0:
                oy6 oy6Var = ((s15) ((cn3) az3Var.f).d).d;
                if (oy6Var != null) {
                    oy6Var.j(i);
                    break;
                }
                break;
            default:
                oy6 oy6Var2 = ((s15) ((cn3) az3Var.f).d).d;
                if (oy6Var2 != null) {
                    oy6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
