// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j75 b;

    public /* synthetic */ b75(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                qpd qpdVar = j75Var.q1;
                de2 de2Var = j75Var.p1;
                if (de2Var != null) {
                    de2Var.d();
                }
                h75 h75Var = j75Var.B1;
                if (h75Var != null) {
                    h75Var.setTranslationY(-qpdVar.d());
                }
                kp kpVar = j75Var.v1;
                if (kpVar != null) {
                    kpVar.setTranslationY(-qpdVar.d());
                }
                j75Var.z0();
                break;
            case 1:
                j75Var.B1.performClick();
                break;
            case 2:
                j75Var.r1.v1();
                break;
            default:
                j75Var.dismiss();
                break;
        }
    }
}
