// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn8 b;

    public /* synthetic */ qn8(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                m11.u(wn8Var.getContext(), "https://" + ye7.t1(wn8Var.T1).N2 + "/nft/" + wn8Var.y2.slug);
                break;
            case 1:
                try {
                    wn8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                wn8Var.j2.c(wn8Var.F2);
                break;
            default:
                wn8Var.J2[0].setVisibility(8);
                break;
        }
    }
}
