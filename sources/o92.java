// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba2 b;

    public /* synthetic */ o92(ba2 ba2Var, byte b) {
        this.a = b;
        this.b = ba2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ba2 ba2Var = this.b;
        switch (b) {
            case 0:
                ba2Var.d0 = true;
                ba2Var.f0();
                break;
            case 1:
                ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(ba2Var.a0));
                ba2Var.c0();
                break;
            case 2:
                ba2Var.e0(false);
                break;
            case 3:
                ba2Var.d0 = true;
                if (ba2Var.b.length() > 0) {
                    ba2Var.a0(ba2Var.b.getText().toString());
                }
                ba2Var.f0();
                break;
            case 4:
                ba2Var.c0();
                break;
            default:
                ba2Var.e0(true);
                break;
        }
    }
}
