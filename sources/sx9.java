// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly9 b;

    public /* synthetic */ sx9(ly9 ly9Var, byte b) {
        this.a = b;
        this.b = ly9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                ly9Var.O0();
                break;
            case 1:
                if (ly9Var.O0 != 0) {
                    ly9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ly9Var.O0 != 1) {
                    ly9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (ly9Var.O0 != 2) {
                    ly9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ly9Var.u0();
                break;
            case 5:
                ly9Var.E0(2147483646, 0, true);
                fk7 fk7Var = ly9Var.S0;
                if (fk7Var != null) {
                    fk7Var.f(false);
                    ly9Var.S0 = null;
                    break;
                }
                break;
            default:
                ly9Var.E0(0, 0, false);
                fk7 fk7Var2 = ly9Var.S0;
                if (fk7Var2 != null) {
                    fk7Var2.f(true);
                    ly9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
