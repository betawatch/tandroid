// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x48 b;

    public /* synthetic */ t48(x48 x48Var, byte b) {
        this.a = b;
        this.b = x48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.c = null;
                q79 q79Var = x48Var.a;
                if (q79Var != null) {
                    q79Var.V();
                    break;
                }
                break;
            default:
                x48Var.b();
                break;
        }
    }
}
