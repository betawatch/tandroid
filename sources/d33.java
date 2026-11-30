// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class d33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e33 b;
    public final /* synthetic */ f13 c;

    public /* synthetic */ d33(e33 e33Var, f13 f13Var, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = f13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f13 f13Var = this.c;
        e33 e33Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = e33Var.f;
                if (q23Var != null) {
                    q23Var.B(f13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 1:
                q23 q23Var2 = e33Var.f;
                if (q23Var2 != null) {
                    q23Var2.B(f13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var3 = e33Var.f;
                if (q23Var3 != null) {
                    q23Var3.B(f13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
        }
    }
}
