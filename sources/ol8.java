// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql8 b;

    public /* synthetic */ ol8(ql8 ql8Var, byte b) {
        this.a = b;
        this.b = ql8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql8 ql8Var = this.b;
        switch (b) {
            case 0:
                ql8Var.d.a(false);
                break;
            default:
                Runnable runnable = ql8Var.I;
                ql8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ql8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
