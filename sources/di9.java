// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class di9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji9 b;

    public /* synthetic */ di9(ji9 ji9Var, byte b) {
        this.a = b;
        this.b = ji9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ji9 ji9Var = this.b;
        switch (b) {
            case 0:
                ii9 ii9Var = ji9Var.a;
                if (ii9Var != null) {
                    ii9Var.u();
                    break;
                }
                break;
            case 1:
                ji9Var.c.a(ji9Var.r);
                hi9 hi9Var = ji9Var.d;
                hi9Var.getClass();
                hi9Var.postRunnable(new gi9(hi9Var, (byte) 1));
                ji9Var.d = null;
                break;
            default:
                ji9Var.c.q(ji9Var.y);
                break;
        }
    }
}
