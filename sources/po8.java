// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo8 b;

    public /* synthetic */ po8(wo8 wo8Var, byte b) {
        this.a = b;
        this.b = wo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wo8 wo8Var = this.b;
        switch (b) {
            case 0:
                n01.u(wo8Var.getContext(), "https://" + ef7.s1(wo8Var.T1).N2 + "/nft/" + wo8Var.y2.slug);
                break;
            case 1:
                try {
                    wo8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                wo8Var.j2.c(wo8Var.F2);
                break;
            default:
                wo8Var.J2[0].setVisibility(8);
                break;
        }
    }
}
