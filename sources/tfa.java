// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xga b;

    public /* synthetic */ tfa(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 0:
                xgaVar.v2 = true;
                or4 or4Var = xgaVar.t2;
                or4Var.r.setText("");
                gl.F3(or4Var.r);
                break;
            default:
                uh6 uh6Var = new uh6((byte) 24);
                if (!xgaVar.d) {
                    uh6Var.run();
                    break;
                } else {
                    or4 or4Var2 = xgaVar.t2;
                    if (or4Var2 != null) {
                        gl.u1(or4Var2.r);
                    }
                    gl.e3(uh6Var, 300L);
                    break;
                }
        }
    }
}
