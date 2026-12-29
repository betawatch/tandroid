// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv8 b;

    public /* synthetic */ kv8(pv8 pv8Var, byte b) {
        this.a = b;
        this.b = pv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pv8 pv8Var = this.b;
        switch (b) {
            case 0:
                f21.u(pv8Var.getContext(), "https://" + mk7.w1(pv8Var.S1).S2 + "/nft/" + pv8Var.x2.slug);
                break;
            case 1:
                try {
                    pv8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pv8Var.i2.c(pv8Var.E2);
                break;
            default:
                pv8Var.I2[0].setVisibility(8);
                break;
        }
    }
}
