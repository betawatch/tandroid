// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ ld2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.g0 = true;
                yd2Var.p0();
                break;
            case 1:
                yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(yd2Var.d0));
                yd2Var.m0();
                break;
            case 2:
                yd2Var.o0(false);
                break;
            case 3:
                yd2Var.g0 = true;
                if (yd2Var.b.length() > 0) {
                    yd2Var.j0(yd2Var.b.getText().toString());
                }
                yd2Var.p0();
                break;
            case 4:
                yd2Var.m0();
                break;
            default:
                yd2Var.o0(true);
                break;
        }
    }
}
