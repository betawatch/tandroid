// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc2 b;

    public /* synthetic */ kc2(xc2 xc2Var, byte b) {
        this.a = b;
        this.b = xc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc2 xc2Var = this.b;
        switch (b) {
            case 0:
                xc2Var.g0 = true;
                xc2Var.o0();
                break;
            case 1:
                xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(xc2Var.d0));
                xc2Var.l0();
                break;
            case 2:
                xc2Var.n0(false);
                break;
            case 3:
                xc2Var.g0 = true;
                if (xc2Var.b.length() > 0) {
                    xc2Var.j0(xc2Var.b.getText().toString());
                }
                xc2Var.o0();
                break;
            case 4:
                xc2Var.l0();
                break;
            default:
                xc2Var.n0(true);
                break;
        }
    }
}
