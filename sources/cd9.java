// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd9 b;

    public /* synthetic */ cd9(dd9 dd9Var, byte b) {
        this.a = b;
        this.b = dd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd9 dd9Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = dd9Var.b.d;
                if (fd9Var != null) {
                    fd9Var.postRunnable(fd9Var.x);
                    break;
                }
                break;
            case 1:
                fd9 fd9Var2 = dd9Var.b.d;
                if (fd9Var2 != null) {
                    fd9Var2.postRunnable(fd9Var2.x);
                    break;
                }
                break;
            default:
                hd9 hd9Var = dd9Var.b;
                fd9 fd9Var3 = hd9Var.d;
                fd9Var3.getClass();
                fd9Var3.postRunnable(new ed9(fd9Var3, (byte) 1));
                hd9Var.d = null;
                break;
        }
    }
}
