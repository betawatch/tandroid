// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class s40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj2 b;
    public final /* synthetic */ wb3 c;

    public /* synthetic */ s40(jj2 jj2Var, wb3 wb3Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = wb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jj2 jj2Var = this.b;
                wb3 wb3Var = this.c;
                synchronized (wb3Var) {
                }
                w40 w40Var = (w40) jj2Var.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) w40Var).a.s;
                nk R = lc3Var.R((b57) lc3Var.d.e);
                lc3Var.V(R, 1013, new hc3(R, wb3Var, (byte) 15));
                break;
            default:
                jj2 jj2Var2 = this.b;
                wb3 wb3Var2 = this.c;
                w40 w40Var2 = (w40) jj2Var2.c;
                String str2 = nkc.a;
                lc3 lc3Var2 = ((v84) w40Var2).a.s;
                nk U = lc3Var2.U();
                lc3Var2.V(U, 1007, new hc3(U, wb3Var2, (byte) 10));
                break;
        }
    }
}
