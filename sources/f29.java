// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n29 b;

    public /* synthetic */ f29(n29 n29Var, byte b) {
        this.a = b;
        this.b = n29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n29 n29Var = this.b;
        switch (b) {
            case 0:
                m31.u(n29Var.getContext(), "https://" + pq7.v1(n29Var.S1).S2 + "/nft/" + n29Var.x2.slug);
                break;
            case 1:
                try {
                    n29Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                n29Var.i2.c(n29Var.E2);
                break;
            default:
                n29Var.I2[0].setVisibility(8);
                break;
        }
    }
}
