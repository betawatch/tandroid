// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn8 b;

    public /* synthetic */ mn8(sn8 sn8Var, byte b) {
        this.a = b;
        this.b = sn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn8 sn8Var = this.b;
        switch (b) {
            case 0:
                i4h.u(sn8Var.getContext(), "https://" + rd7.w1(sn8Var.S1).S2 + "/nft/" + sn8Var.x2.slug);
                break;
            case 1:
                try {
                    sn8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                sn8Var.i2.c(sn8Var.E2);
                break;
            default:
                sn8Var.I2[0].setVisibility(8);
                break;
        }
    }
}
