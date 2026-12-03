// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq8 b;

    public /* synthetic */ iq8(pq8 pq8Var, byte b) {
        this.a = b;
        this.b = pq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq8 pq8Var = this.b;
        switch (b) {
            case 0:
                k11.u(pq8Var.getContext(), "https://" + yg7.s1(pq8Var.P1).N2 + "/nft/" + pq8Var.u2.slug);
                break;
            case 1:
                try {
                    pq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pq8Var.f2.c(pq8Var.B2);
                break;
            default:
                pq8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
