// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd9 b;

    public /* synthetic */ bd9(hd9 hd9Var, byte b) {
        this.a = b;
        this.b = hd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd9 hd9Var = this.b;
        switch (b) {
            case 0:
                gd9 gd9Var = hd9Var.a;
                if (gd9Var != null) {
                    gd9Var.r();
                    break;
                }
                break;
            case 1:
                hd9Var.c.a(hd9Var.r);
                fd9 fd9Var = hd9Var.d;
                fd9Var.getClass();
                fd9Var.postRunnable(new ed9(fd9Var, (byte) 1));
                hd9Var.d = null;
                break;
            default:
                hd9Var.c.q(hd9Var.y);
                break;
        }
    }
}
