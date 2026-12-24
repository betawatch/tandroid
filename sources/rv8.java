// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv8 b;

    public /* synthetic */ rv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                s11.u(yv8Var.getContext(), "https://" + pk7.u1(yv8Var.P1).P2 + "/nft/" + yv8Var.u2.slug);
                break;
            case 1:
                try {
                    yv8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                yv8Var.f2.c(yv8Var.B2);
                break;
            default:
                yv8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
