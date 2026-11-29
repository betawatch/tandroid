// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk7 b;

    public /* synthetic */ mk7(uk7 uk7Var, byte b) {
        this.a = b;
        this.b = uk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk7 uk7Var = this.b;
        switch (b) {
            case 0:
                uk7Var.dismiss();
                break;
            case 1:
                uk7Var.c1(true, false);
                break;
            default:
                uk7Var.c1(true, false);
                break;
        }
    }
}
