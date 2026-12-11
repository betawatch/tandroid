// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq3 b;

    public /* synthetic */ dq3(lq3 lq3Var, byte b) {
        this.a = b;
        this.b = lq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lq3 lq3Var = this.b;
        switch (b) {
            case 0:
                lq3Var.h = true;
                lq3Var.d(null);
                break;
            case 1:
                lq3Var.d(null);
                break;
            case 2:
                lq3Var.d(null);
                break;
            default:
                lq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
