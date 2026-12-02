// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq8 b;

    public /* synthetic */ up8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 0:
                y01.u(bq8Var.getContext(), "https://" + fg7.s1(bq8Var.P1).N2 + "/nft/" + bq8Var.u2.slug);
                break;
            case 1:
                try {
                    bq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bq8Var.f2.c(bq8Var.B2);
                break;
            default:
                bq8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
