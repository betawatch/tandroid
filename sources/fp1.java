// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements lr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ fp1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // lr7
    public final void a(int i) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                if (zw1Var.getParentActivity() != null && zw1Var.fragmentView != null && i > 0) {
                    d51.b0(zw1Var).m(c51.r, i, 0, 0, zw1Var.Ka).j();
                    break;
                }
                break;
            case 1:
                zw1 zw1Var2 = this.b;
                if (i != 0) {
                    zw1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    zw1Var2.H6 = false;
                    zw1Var2.aa();
                    break;
                }
            default:
                if (i != 0) {
                    zw1Var.finishFragment();
                    break;
                } else {
                    zw1Var.Hd(true);
                    break;
                }
        }
    }
}
