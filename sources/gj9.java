// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj9 b;

    public /* synthetic */ gj9(hj9 hj9Var, byte b) {
        this.a = b;
        this.b = hj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hj9 hj9Var = this.b;
        switch (b) {
            case 0:
                jj9 jj9Var = hj9Var.b.d;
                if (jj9Var != null) {
                    jj9Var.postRunnable(jj9Var.x);
                    break;
                }
                break;
            case 1:
                jj9 jj9Var2 = hj9Var.b.d;
                if (jj9Var2 != null) {
                    jj9Var2.postRunnable(jj9Var2.x);
                    break;
                }
                break;
            default:
                lj9 lj9Var = hj9Var.b;
                jj9 jj9Var3 = lj9Var.d;
                jj9Var3.getClass();
                jj9Var3.postRunnable(new ij9(jj9Var3, (byte) 1));
                lj9Var.d = null;
                break;
        }
    }
}
