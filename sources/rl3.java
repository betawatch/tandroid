// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw9 b;

    public /* synthetic */ rl3(uw9 uw9Var, byte b) {
        this.a = b;
        this.b = uw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uw9 uw9Var = this.b;
        switch (b) {
            case 0:
                hh4 hh4Var = uw9Var.E0;
                if (hh4Var != null) {
                    ((oh3) hh4Var).h(false, null, uw9Var.C0, uw9Var.D0);
                    break;
                }
                break;
            default:
                uw9Var.c = yl3.d;
                uw9Var.M.clear();
                int i = uw9Var.J0;
                if (i >= 0 && i < uw9Var.b()) {
                    uw9Var.g(uw9Var.J0);
                }
                uw9Var.P();
                break;
        }
    }
}
