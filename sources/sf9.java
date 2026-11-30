// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ sf9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                vg9 vg9Var = eh9Var.e;
                if (vg9Var != null) {
                    vg9Var.s(eh9Var.K);
                    break;
                }
                break;
            case 1:
                eh9Var.e.t(ug9.a);
                break;
            case 2:
                eh9Var.e.t(ug9.b);
                break;
            default:
                eh9Var.e.t(ug9.c);
                break;
        }
    }
}
