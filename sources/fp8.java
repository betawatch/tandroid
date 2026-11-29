// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp8 b;

    public /* synthetic */ fp8(kp8 kp8Var, byte b) {
        this.a = b;
        this.b = kp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp8 kp8Var = this.b;
        switch (b) {
            case 0:
                kl2 kl2Var = kp8Var.h;
                if (kl2Var != null) {
                    kl2Var.close();
                    break;
                }
                break;
            default:
                kp8Var.a();
                break;
        }
    }
}
