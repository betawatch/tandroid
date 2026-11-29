// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class um4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an4 b;

    public /* synthetic */ um4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                an4Var.t();
                if (an4Var.b.i()) {
                    hm.d3(this, 500L);
                    break;
                }
                break;
            default:
                if (!an4Var.b.G()) {
                    an4Var.x = false;
                    an4Var.q(false);
                    an4Var.z = false;
                    break;
                } else {
                    hm.d3(this, 1500L);
                    break;
                }
        }
    }
}
