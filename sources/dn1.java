// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex9 b;

    public /* synthetic */ dn1(ex9 ex9Var, byte b) {
        this.a = b;
        this.b = ex9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex9 ex9Var = this.b;
        switch (b) {
            case 0:
                if (!ex9Var.N) {
                    ex9Var.N = true;
                    ex9Var.a(new dn1(ex9Var, (byte) 2), false);
                    ex9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                ex9Var.dismiss();
                break;
            case 2:
                ex9Var.getClass();
                hm.c3(new dn1(ex9Var, (byte) 4));
                break;
            case 3:
                hm.c3(new dn1(ex9Var, (byte) 5));
                break;
            case 4:
                ex9Var.c();
                break;
            default:
                ex9Var.b();
                break;
        }
    }
}
