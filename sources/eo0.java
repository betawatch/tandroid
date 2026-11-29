// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to0 b;

    public /* synthetic */ eo0(to0 to0Var, byte b) {
        this.a = b;
        this.b = to0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        to0 to0Var = this.b;
        switch (b) {
            case 0:
                to0Var.a(null);
                break;
            default:
                hm.c3(new eo0(to0Var, (byte) 0));
                break;
        }
    }
}
