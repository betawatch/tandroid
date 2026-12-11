// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi9 b;

    public /* synthetic */ ei9(fi9 fi9Var, byte b) {
        this.a = b;
        this.b = fi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fi9 fi9Var = this.b;
        switch (b) {
            case 0:
                hi9 hi9Var = fi9Var.b.d;
                if (hi9Var != null) {
                    hi9Var.postRunnable(hi9Var.x);
                    break;
                }
                break;
            case 1:
                hi9 hi9Var2 = fi9Var.b.d;
                if (hi9Var2 != null) {
                    hi9Var2.postRunnable(hi9Var2.x);
                    break;
                }
                break;
            default:
                ji9 ji9Var = fi9Var.b;
                hi9 hi9Var3 = ji9Var.d;
                hi9Var3.getClass();
                hi9Var3.postRunnable(new gi9(hi9Var3, (byte) 1));
                ji9Var.d = null;
                break;
        }
    }
}
