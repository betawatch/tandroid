// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd2 b;

    public /* synthetic */ kd2(xd2 xd2Var, byte b) {
        this.a = b;
        this.b = xd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xd2 xd2Var = this.b;
        switch (b) {
            case 0:
                xd2Var.g0 = true;
                xd2Var.p0();
                break;
            case 1:
                xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(xd2Var.d0));
                xd2Var.m0();
                break;
            case 2:
                xd2Var.o0(false);
                break;
            case 3:
                xd2Var.g0 = true;
                if (xd2Var.b.length() > 0) {
                    xd2Var.j0(xd2Var.b.getText().toString());
                }
                xd2Var.p0();
                break;
            case 4:
                xd2Var.m0();
                break;
            default:
                xd2Var.o0(true);
                break;
        }
    }
}
