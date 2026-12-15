// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj9 b;

    public /* synthetic */ kj9(lj9 lj9Var, byte b) {
        this.a = b;
        this.b = lj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj9 lj9Var = this.b;
        switch (b) {
            case 0:
                nj9 nj9Var = lj9Var.b.d;
                if (nj9Var != null) {
                    nj9Var.postRunnable(nj9Var.x);
                    break;
                }
                break;
            case 1:
                nj9 nj9Var2 = lj9Var.b.d;
                if (nj9Var2 != null) {
                    nj9Var2.postRunnable(nj9Var2.x);
                    break;
                }
                break;
            default:
                pj9 pj9Var = lj9Var.b;
                nj9 nj9Var3 = pj9Var.d;
                nj9Var3.getClass();
                nj9Var3.postRunnable(new mj9(nj9Var3, (byte) 1));
                pj9Var.d = null;
                break;
        }
    }
}
