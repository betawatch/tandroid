// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m75 b;

    public /* synthetic */ e75(m75 m75Var, byte b) {
        this.a = b;
        this.b = m75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m75 m75Var = this.b;
        switch (b) {
            case 0:
                zqd zqdVar = m75Var.p1;
                ee2 ee2Var = m75Var.o1;
                if (ee2Var != null) {
                    ee2Var.d();
                }
                k75 k75Var = m75Var.A1;
                if (k75Var != null) {
                    k75Var.setTranslationY(-zqdVar.d());
                }
                kp kpVar = m75Var.u1;
                if (kpVar != null) {
                    kpVar.setTranslationY(-zqdVar.d());
                }
                m75Var.z0();
                break;
            case 1:
                m75Var.A1.performClick();
                break;
            case 2:
                m75Var.q1.v1();
                break;
            default:
                m75Var.dismiss();
                break;
        }
    }
}
