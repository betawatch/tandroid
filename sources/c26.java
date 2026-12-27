// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f26 b;

    public /* synthetic */ c26(f26 f26Var, byte b) {
        this.a = b;
        this.b = f26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f26 f26Var = this.b;
        switch (b) {
            case 0:
                o31 o31Var = f26Var.A;
                if (o31Var != null) {
                    f26Var.a.g(o31Var);
                    f26Var.A = null;
                    break;
                }
                break;
            default:
                f26Var.a(null, true, null);
                break;
        }
    }
}
