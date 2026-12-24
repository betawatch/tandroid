// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv1 b;

    public /* synthetic */ gv1(hv1 hv1Var, byte b) {
        this.a = b;
        this.b = hv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hv1 hv1Var = this.b;
        switch (b) {
            case 0:
                lu1 lu1Var = hv1Var.L.e0;
                if (lu1Var != null) {
                    lu1Var.X0 = false;
                    q12 q12Var = lu1Var.Y0;
                    if (q12Var != null) {
                        q12Var.s(false);
                        break;
                    }
                }
                break;
            default:
                lu1 lu1Var2 = hv1Var.L.e0;
                if (lu1Var2 != null) {
                    lu1Var2.u1();
                    break;
                }
                break;
        }
    }
}
