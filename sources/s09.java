// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z09 b;

    public /* synthetic */ s09(z09 z09Var, byte b) {
        this.a = b;
        this.b = z09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z09 z09Var = this.b;
        switch (b) {
            case 0:
                l21.u(z09Var.getContext(), "https://" + ep7.s1(z09Var.S1).S2 + "/nft/" + z09Var.x2.slug);
                break;
            case 1:
                try {
                    z09Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                z09Var.i2.c(z09Var.E2);
                break;
            default:
                z09Var.I2[0].setVisibility(8);
                break;
        }
    }
}
