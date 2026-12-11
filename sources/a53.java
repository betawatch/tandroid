// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class a53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b53 b;
    public final /* synthetic */ b33 c;

    public /* synthetic */ a53(b53 b53Var, b33 b33Var, byte b) {
        this.a = b;
        this.b = b53Var;
        this.c = b33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b33 b33Var = this.c;
        b53 b53Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = b53Var.f;
                if (n43Var != null) {
                    n43Var.D(b33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            case 1:
                n43 n43Var2 = b53Var.f;
                if (n43Var2 != null) {
                    n43Var2.D(b33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var3 = b53Var.f;
                if (n43Var3 != null) {
                    n43Var3.D(b33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
        }
    }
}
