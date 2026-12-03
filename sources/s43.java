// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                    ov5.e("callback");
                    throw null;
                }
            case 1:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 != null) {
                    e43Var2.a(s23Var);
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var3 = t43Var.f;
                if (e43Var3 != null) {
                    e43Var3.a(s23Var);
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
        }
    }
}
