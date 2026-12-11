// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class u40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj2 b;
    public final /* synthetic */ cl5 c;

    public /* synthetic */ u40(jj2 jj2Var, cl5 cl5Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = cl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cl5 cl5Var = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                w40 w40Var = (w40) jj2Var.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) w40Var).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1032, new kc3(U, cl5Var, (byte) 7));
                break;
            default:
                w40 w40Var2 = (w40) jj2Var.c;
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) w40Var2).a.s;
                nk U2 = lc3Var2.U();
                lc3Var2.V(U2, 1031, new hc3(U2, cl5Var, (byte) 20));
                break;
        }
    }
}
