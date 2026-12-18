// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx2 b;

    public /* synthetic */ mx2(yx2 yx2Var, byte b) {
        this.a = b;
        this.b = yx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                yx2Var.l0();
                break;
            case 1:
                if (yx2Var.N) {
                    yx2Var.d.d.requestFocus();
                    cm.H3(yx2Var.d.d);
                    break;
                }
                break;
            default:
                yx2Var.presentFragment(zw1.ka(yx2Var.L), true);
                break;
        }
    }
}
