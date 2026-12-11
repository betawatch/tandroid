// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ke4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe4 b;

    public /* synthetic */ ke4(pe4 pe4Var, byte b) {
        this.a = b;
        this.b = pe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = pe4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = pe4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
