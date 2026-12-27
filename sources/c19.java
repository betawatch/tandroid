// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j19 b;

    public /* synthetic */ c19(j19 j19Var, byte b) {
        this.a = b;
        this.b = j19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j19 j19Var = this.b;
        switch (b) {
            case 0:
                f31.u(j19Var.getContext(), "https://" + wp7.w1(j19Var.S1).S2 + "/nft/" + j19Var.x2.slug);
                break;
            case 1:
                try {
                    j19Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                j19Var.i2.c(j19Var.E2);
                break;
            default:
                j19Var.I2[0].setVisibility(8);
                break;
        }
    }
}
