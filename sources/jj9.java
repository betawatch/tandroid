// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj9 b;

    public /* synthetic */ jj9(pj9 pj9Var, byte b) {
        this.a = b;
        this.b = pj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj9 pj9Var = this.b;
        switch (b) {
            case 0:
                oj9 oj9Var = pj9Var.a;
                if (oj9Var != null) {
                    oj9Var.u();
                    break;
                }
                break;
            case 1:
                pj9Var.c.a(pj9Var.r);
                nj9 nj9Var = pj9Var.d;
                nj9Var.getClass();
                nj9Var.postRunnable(new mj9(nj9Var, (byte) 1));
                pj9Var.d = null;
                break;
            default:
                pj9Var.c.q(pj9Var.y);
                break;
        }
    }
}
