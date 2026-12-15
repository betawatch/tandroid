// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y89 b;

    public /* synthetic */ t89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                if (y89Var.h == null && y89Var.d != null && !y89Var.isFinished && y89Var.getParentActivity() != null) {
                    y89Var.h0(y89Var.d.H0(), 0.0f, true);
                    y89Var.h.setVisibility(4);
                    o14 o14Var = y89Var.y;
                    if (o14Var != null) {
                        o14Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                o14 o14Var2 = y89Var.y;
                if (o14Var2 != null) {
                    o14Var2.invalidate();
                }
                y89Var.o0();
                break;
            default:
                y89Var.m0();
                break;
        }
    }
}
