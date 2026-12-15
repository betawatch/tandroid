// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class g43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k43 b;
    public final /* synthetic */ o33 c;

    public /* synthetic */ g43(k43 k43Var, o33 o33Var, byte b) {
        this.a = b;
        this.b = k43Var;
        this.c = o33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        k43 k43Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = k43Var.f;
                if (a53Var != null) {
                    a53Var.M(obj);
                    return;
                } else {
                    dy5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = k43Var.f;
                if (a53Var2 == null) {
                    dy5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new n33("No provider data returned", (byte) 2);
                }
                a53Var2.M(obj);
                return;
        }
    }
}
