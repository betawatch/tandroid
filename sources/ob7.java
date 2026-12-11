// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc7 b;

    public /* synthetic */ ob7(dc7 dc7Var, byte b) {
        this.a = b;
        this.b = dc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                dc7Var.l();
                break;
            case 1:
                dc7Var.getClass();
                pxa.f(false);
                pxa pxaVar = dc7Var.i0;
                if (pxaVar != null) {
                    pxaVar.b(dc7Var.F);
                }
                am.f3(new ob7(dc7Var, b2));
                break;
            case 2:
                pxa.f(false);
                pxa pxaVar2 = dc7Var.i0;
                if (pxaVar2 != null) {
                    pxaVar2.b(dc7Var.F);
                }
                am.f3(new ob7(dc7Var, (byte) 3));
                break;
            default:
                dc7Var.k();
                break;
        }
    }
}
