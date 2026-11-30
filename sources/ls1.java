// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms1 b;

    public /* synthetic */ ls1(ms1 ms1Var, byte b) {
        this.a = b;
        this.b = ms1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ms1 ms1Var = this.b;
        switch (b) {
            case 0:
                pr1 pr1Var = ms1Var.I.a0;
                if (pr1Var != null) {
                    pr1Var.o1();
                    break;
                }
                break;
            default:
                pr1 pr1Var2 = ms1Var.I.a0;
                if (pr1Var2 != null) {
                    pr1Var2.U0 = false;
                    py1 py1Var = pr1Var2.V0;
                    if (py1Var != null) {
                        py1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
