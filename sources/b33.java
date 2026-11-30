// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class b33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e33 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ b33(e33 e33Var, Throwable th, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        e33 e33Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = e33Var.f;
                if (q23Var != null) {
                    q23Var.B(new b23(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var2 = e33Var.f;
                if (q23Var2 != null) {
                    q23Var2.B(new e13(th.getMessage(), (byte) 2));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
        }
    }
}
