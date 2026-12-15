// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu8 b;

    public /* synthetic */ au8(hu8 hu8Var, byte b) {
        this.a = b;
        this.b = hu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hu8 hu8Var = this.b;
        switch (b) {
            case 0:
                v11.u(hu8Var.getContext(), "https://" + oj7.s1(hu8Var.P1).P2 + "/nft/" + hu8Var.u2.slug);
                break;
            case 1:
                try {
                    hu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                hu8Var.f2.c(hu8Var.B2);
                break;
            default:
                hu8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
