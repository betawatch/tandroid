// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca2 b;

    public /* synthetic */ p92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                ca2Var.d0 = true;
                ca2Var.g0();
                break;
            case 1:
                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(ca2Var.a0));
                ca2Var.d0();
                break;
            case 2:
                ca2Var.f0(false);
                break;
            case 3:
                ca2Var.d0 = true;
                if (ca2Var.b.length() > 0) {
                    ca2Var.b0(ca2Var.b.getText().toString());
                }
                ca2Var.g0();
                break;
            case 4:
                ca2Var.d0();
                break;
            default:
                ca2Var.f0(true);
                break;
        }
    }
}
