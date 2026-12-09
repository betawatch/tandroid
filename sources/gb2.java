// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb2 b;

    public /* synthetic */ gb2(tb2 tb2Var, byte b) {
        this.a = b;
        this.b = tb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tb2 tb2Var = this.b;
        switch (b) {
            case 0:
                tb2Var.d0 = true;
                tb2Var.h0();
                break;
            case 1:
                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(tb2Var.a0));
                tb2Var.e0();
                break;
            case 2:
                tb2Var.g0(false);
                break;
            case 3:
                tb2Var.d0 = true;
                if (tb2Var.b.length() > 0) {
                    tb2Var.c0(tb2Var.b.getText().toString());
                }
                tb2Var.h0();
                break;
            case 4:
                tb2Var.e0();
                break;
            default:
                tb2Var.g0(true);
                break;
        }
    }
}
