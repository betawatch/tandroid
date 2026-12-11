// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class t33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x33 b;
    public final /* synthetic */ b33 c;

    public /* synthetic */ t33(x33 x33Var, b33 b33Var, byte b) {
        this.a = b;
        this.b = x33Var;
        this.c = b33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        x33 x33Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = x33Var.f;
                if (n43Var != null) {
                    n43Var.D(obj);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = x33Var.f;
                if (n43Var2 == null) {
                    fx5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new a33("No provider data returned", (byte) 2);
                }
                n43Var2.D(obj);
                return;
        }
    }
}
