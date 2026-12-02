// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv2 b;

    public /* synthetic */ tu2(fv2 fv2Var, byte b) {
        this.a = b;
        this.b = fv2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fv2 fv2Var = this.b;
        switch (b) {
            case 0:
                fv2Var.e0();
                break;
            case 1:
                if (fv2Var.K) {
                    fv2Var.d.d.requestFocus();
                    gl.F3(fv2Var.d.d);
                    break;
                }
                break;
            default:
                fv2Var.presentFragment(ov1.ga(fv2Var.I), true);
                break;
        }
    }
}
