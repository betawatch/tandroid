// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on8 b;

    public /* synthetic */ hn8(on8 on8Var, byte b) {
        this.a = b;
        this.b = on8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        on8 on8Var = this.b;
        switch (b) {
            case 0:
                n01.u(on8Var.getContext(), "https://" + ce7.s1(on8Var.T1).N2 + "/nft/" + on8Var.y2.slug);
                break;
            case 1:
                try {
                    on8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                on8Var.j2.c(on8Var.F2);
                break;
            default:
                on8Var.J2[0].setVisibility(8);
                break;
        }
    }
}
