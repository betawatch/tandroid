// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p26 b;

    public /* synthetic */ m26(p26 p26Var, byte b) {
        this.a = b;
        this.b = p26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p26 p26Var = this.b;
        switch (b) {
            case 0:
                v31 v31Var = p26Var.A;
                if (v31Var != null) {
                    p26Var.a.g(v31Var);
                    p26Var.A = null;
                    break;
                }
                break;
            default:
                p26Var.a(null, true, null);
                break;
        }
    }
}
