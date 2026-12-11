// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class em3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm3 b;

    public /* synthetic */ em3(lm3 lm3Var, byte b) {
        this.a = b;
        this.b = lm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lm3 lm3Var = this.b;
        switch (b) {
            case 0:
                for (zl3 zl3Var : lm3Var.S.f0) {
                    ((pa6) zl3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                lm3Var.K();
                break;
        }
    }
}
