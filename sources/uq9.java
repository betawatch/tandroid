// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar9 b;

    public /* synthetic */ uq9(ar9 ar9Var, byte b) {
        this.a = b;
        this.b = ar9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar9 ar9Var = this.b;
        switch (b) {
            case 0:
                zq9 zq9Var = ar9Var.a;
                if (zq9Var != null) {
                    zq9Var.H();
                    break;
                }
                break;
            case 1:
                ar9Var.c.a(ar9Var.r);
                yq9 yq9Var = ar9Var.d;
                yq9Var.getClass();
                yq9Var.postRunnable(new xq9(yq9Var, (byte) 1));
                ar9Var.d = null;
                break;
            default:
                ar9Var.c.q(ar9Var.y);
                break;
        }
    }
}
