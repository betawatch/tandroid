// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class doc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qec b;
    public final /* synthetic */ wb3 c;

    public /* synthetic */ doc(qec qecVar, wb3 wb3Var, byte b) {
        this.a = b;
        this.b = qecVar;
        this.c = wb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qec qecVar = this.b;
                wb3 wb3Var = this.c;
                eoc eocVar = (eoc) qecVar.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) eocVar).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1015, new hc3(U, wb3Var, (byte) 24));
                break;
            default:
                qec qecVar2 = this.b;
                wb3 wb3Var2 = this.c;
                synchronized (wb3Var2) {
                }
                eoc eocVar2 = (eoc) qecVar2.c;
                String str2 = nkc.a;
                a94 a94Var = ((v84) eocVar2).a;
                lc3 lc3Var2 = a94Var.s;
                nk R = lc3Var2.R((b57) lc3Var2.d.e);
                lc3Var2.V(R, 1020, new lv2(R, wb3Var2, (byte) 17));
                a94Var.S = null;
                break;
        }
    }
}
