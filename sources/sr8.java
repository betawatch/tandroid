// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr8 b;

    public /* synthetic */ sr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                l11.u(zr8Var.getContext(), "https://" + kh7.s1(zr8Var.P1).P2 + "/nft/" + zr8Var.u2.slug);
                break;
            case 1:
                try {
                    zr8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                zr8Var.f2.c(zr8Var.B2);
                break;
            default:
                zr8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
