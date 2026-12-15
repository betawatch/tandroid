// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ am5 c;

    public /* synthetic */ v40(vj2 vj2Var, am5 am5Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = am5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        am5 am5Var = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) vj2Var.c;
                String str = pmc.a;
                zc3 zc3Var = ((m94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1032, new yc3(U, am5Var, (byte) 7));
                break;
            default:
                x40 x40Var2 = (x40) vj2Var.c;
                String str2 = pmc.a;
                zc3 zc3Var2 = ((m94) x40Var2).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1031, new vc3(U2, am5Var, (byte) 20));
                break;
        }
    }
}
