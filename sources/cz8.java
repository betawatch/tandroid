// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;

    public /* synthetic */ cz8(kz8 kz8Var, boolean z) {
        this.a = (byte) 0;
        this.b = kz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new cz8(kz8Var, (byte) 3));
                eg2 eg2Var = kz8Var.P;
                if (eg2Var != null) {
                    eg2Var.setVisibility(0);
                    eg2 eg2Var2 = kz8Var.P;
                    eg2Var2.j6 = null;
                    eg2Var2.invalidate();
                }
                qw1 qw1Var = kz8Var.i0;
                if (qw1Var != null) {
                    cn.g3(qw1Var);
                    kz8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                kz8Var.b(false);
                break;
            case 2:
                kz8Var.b(false);
                break;
            default:
                kz8Var.c();
                break;
        }
    }

    public /* synthetic */ cz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }
}
