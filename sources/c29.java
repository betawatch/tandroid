// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j29 b;

    public /* synthetic */ c29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                g31.u(j29Var.getContext(), "https://" + kq7.w1(j29Var.S1).S2 + "/nft/" + j29Var.x2.slug);
                break;
            case 1:
                try {
                    j29Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                j29Var.i2.c(j29Var.E2);
                break;
            default:
                j29Var.I2[0].setVisibility(8);
                break;
        }
    }
}
