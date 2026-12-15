// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class v40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ zl5 c;

    public /* synthetic */ v40(vj2 vj2Var, zl5 zl5Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = zl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zl5 zl5Var = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) vj2Var.c;
                String str = nmc.a;
                zc3 zc3Var = ((l94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1032, new yc3(U, zl5Var, (byte) 7));
                break;
            default:
                x40 x40Var2 = (x40) vj2Var.c;
                String str2 = nmc.a;
                zc3 zc3Var2 = ((l94) x40Var2).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1031, new vc3(U2, zl5Var, (byte) 20));
                break;
        }
    }
}
