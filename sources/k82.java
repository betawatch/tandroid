// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv3 b;

    public /* synthetic */ k82(hv3 hv3Var, byte b) {
        this.a = b;
        this.b = hv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hv3 hv3Var = this.b;
        switch (b) {
            case 0:
                gv3 gv3Var = hv3Var.d;
                gv3Var.requestFocus();
                gl.F3(gv3Var);
                break;
            default:
                gl.u1(hv3Var.d);
                break;
        }
    }
}
