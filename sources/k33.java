// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class k33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o33 b;
    public final /* synthetic */ s23 c;

    public /* synthetic */ k33(o33 o33Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = o33Var;
        this.c = s23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = o33Var.f;
                if (e43Var != null) {
                    e43Var.a(obj);
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = o33Var.f;
                if (e43Var2 == null) {
                    ov5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new r23("No provider data returned", (byte) 2);
                }
                e43Var2.a(obj);
                return;
        }
    }
}
