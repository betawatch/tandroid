// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class s43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t43 b;
    public final /* synthetic */ s23 c;

    public /* synthetic */ s43(t43 t43Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = t43Var;
        this.c = s23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s23 s23Var = this.c;
        t43 t43Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = t43Var.f;
                if (e43Var != null) {
                    e43Var.a(s23Var);
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            case 1:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 != null) {
                    e43Var2.a(s23Var);
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var3 = t43Var.f;
                if (e43Var3 != null) {
                    e43Var3.a(s23Var);
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
        }
    }
}
