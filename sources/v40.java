// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class v40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ cm5 c;

    public /* synthetic */ v40(vj2 vj2Var, cm5 cm5Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = cm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cm5 cm5Var = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) vj2Var.c;
                String str = smc.a;
                zc3 zc3Var = ((m94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1032, new yc3(U, cm5Var, (byte) 7));
                break;
            default:
                x40 x40Var2 = (x40) vj2Var.c;
                String str2 = smc.a;
                zc3 zc3Var2 = ((m94) x40Var2).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1031, new vc3(U2, cm5Var, (byte) 20));
                break;
        }
    }
}
