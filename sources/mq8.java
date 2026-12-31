// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq8 b;

    public /* synthetic */ mq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                j4h.u(sq8Var.getContext(), "https://" + gg7.w1(sq8Var.S1).S2 + "/nft/" + sq8Var.x2.slug);
                break;
            case 1:
                try {
                    sq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                sq8Var.i2.c(sq8Var.E2);
                break;
            default:
                sq8Var.I2[0].setVisibility(8);
                break;
        }
    }
}
