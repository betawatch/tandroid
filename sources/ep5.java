// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ep5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ ep5(gp5 gp5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = gp5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        gp5 gp5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                gp5Var.h.u.remove(gp5Var.a.e);
                hl.d3(new ep5(gp5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                zo5 zo5Var = gp5Var.a;
                if (!booleanValue) {
                    lq7.f(zo5Var.o).k(lq7.Z1, zo5Var.e, 2);
                    break;
                } else {
                    lq7.f(zo5Var.o).k(lq7.Y1, zo5Var.e, zo5Var.p);
                    break;
                }
        }
    }
}
