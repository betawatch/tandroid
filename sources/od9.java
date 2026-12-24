// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class od9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud9 b;

    public /* synthetic */ od9(ud9 ud9Var, byte b) {
        this.a = b;
        this.b = ud9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 0:
                ud9Var.h0 = true;
                break;
            case 1:
                ud9Var.x();
                break;
            default:
                if (!ud9Var.n0) {
                    i77 i77Var = ud9Var.M;
                    i77Var.getClass();
                    i77Var.R(ud9Var);
                    break;
                }
                break;
        }
    }
}
