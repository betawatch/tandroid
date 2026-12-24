// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class as9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs9 b;

    public /* synthetic */ as9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                ds9 ds9Var = bs9Var.b.d;
                if (ds9Var != null) {
                    ds9Var.postRunnable(ds9Var.x);
                    break;
                }
                break;
            case 1:
                ds9 ds9Var2 = bs9Var.b.d;
                if (ds9Var2 != null) {
                    ds9Var2.postRunnable(ds9Var2.x);
                    break;
                }
                break;
            default:
                fs9 fs9Var = bs9Var.b;
                ds9 ds9Var3 = fs9Var.d;
                ds9Var3.getClass();
                ds9Var3.postRunnable(new cs9(ds9Var3, (byte) 1));
                fs9Var.d = null;
                break;
        }
    }
}
