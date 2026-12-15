// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu8 b;

    public /* synthetic */ ut8(bu8 bu8Var, byte b) {
        this.a = b;
        this.b = bu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bu8 bu8Var = this.b;
        switch (b) {
            case 0:
                v11.u(bu8Var.getContext(), "https://" + ij7.s1(bu8Var.P1).P2 + "/nft/" + bu8Var.u2.slug);
                break;
            case 1:
                try {
                    bu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bu8Var.f2.c(bu8Var.B2);
                break;
            default:
                bu8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
