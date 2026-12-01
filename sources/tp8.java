// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq8 b;

    public /* synthetic */ tp8(aq8 aq8Var, byte b) {
        this.a = b;
        this.b = aq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aq8 aq8Var = this.b;
        switch (b) {
            case 0:
                y01.u(aq8Var.getContext(), "https://" + fg7.s1(aq8Var.P1).N2 + "/nft/" + aq8Var.u2.slug);
                break;
            case 1:
                try {
                    aq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                aq8Var.f2.c(aq8Var.B2);
                break;
            default:
                aq8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
