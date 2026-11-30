// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
