// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ija b;

    public /* synthetic */ dia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 0:
                ijaVar.r2 = true;
                qs4 qs4Var = ijaVar.p2;
                qs4Var.r.setText("");
                gl.F3(qs4Var.r);
                break;
            default:
                xj6 xj6Var = new xj6((byte) 24);
                if (!ijaVar.d) {
                    xj6Var.run();
                    break;
                } else {
                    qs4 qs4Var2 = ijaVar.p2;
                    if (qs4Var2 != null) {
                        gl.u1(qs4Var2.r);
                    }
                    gl.e3(xj6Var, 300L);
                    break;
                }
        }
    }
}
