// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class r40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ r40(jj2 jj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                w40 w40Var = (w40) jj2Var.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) w40Var).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1029, new hc3(U, exc, (byte) 5));
                break;
            default:
                w40 w40Var2 = (w40) jj2Var.c;
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) w40Var2).a.s;
                nk U2 = lc3Var2.U();
                lc3Var2.V(U2, 1014, new hc3(U2, exc, (byte) 27));
                break;
        }
    }
}
