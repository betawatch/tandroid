// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo6 b;

    public /* synthetic */ fl6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.b[lo6Var.a].d();
                lo6Var.z1(true, true);
                break;
            default:
                lo6Var.o0 = true;
                if (lo6Var.a != 0) {
                    lo6Var.L1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
