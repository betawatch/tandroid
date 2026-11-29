// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz7 b;

    public /* synthetic */ tz7(wz7 wz7Var, byte b) {
        this.a = b;
        this.b = wz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.c = null;
                dr8 dr8Var = wz7Var.a;
                if (dr8Var != null) {
                    dr8Var.a0();
                    break;
                }
                break;
            default:
                wz7Var.b();
                break;
        }
    }
}
