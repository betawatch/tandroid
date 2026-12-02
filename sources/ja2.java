// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa2 b;

    public /* synthetic */ ja2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                wa2Var.d0 = true;
                wa2Var.h0();
                break;
            case 1:
                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(wa2Var.a0));
                wa2Var.e0();
                break;
            case 2:
                wa2Var.g0(false);
                break;
            case 3:
                wa2Var.d0 = true;
                if (wa2Var.b.length() > 0) {
                    wa2Var.c0(wa2Var.b.getText().toString());
                }
                wa2Var.h0();
                break;
            case 4:
                wa2Var.e0();
                break;
            default:
                wa2Var.g0(true);
                break;
        }
    }
}
