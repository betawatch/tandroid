// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb2 b;

    public /* synthetic */ eb2(rb2 rb2Var, byte b) {
        this.a = b;
        this.b = rb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                rb2Var.d0 = true;
                rb2Var.i0();
                break;
            case 1:
                rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(rb2Var.a0));
                rb2Var.f0();
                break;
            case 2:
                rb2Var.h0(false);
                break;
            case 3:
                rb2Var.d0 = true;
                if (rb2Var.b.length() > 0) {
                    rb2Var.d0(rb2Var.b.getText().toString());
                }
                rb2Var.i0();
                break;
            case 4:
                rb2Var.f0();
                break;
            default:
                rb2Var.h0(true);
                break;
        }
    }
}
