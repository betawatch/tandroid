// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class j33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n33 b;
    public final /* synthetic */ t23 c;

    public /* synthetic */ j33(n33 n33Var, t23 t23Var, byte b) {
        this.a = b;
        this.b = n33Var;
        this.c = t23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        n33 n33Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = n33Var.f;
                if (d43Var != null) {
                    d43Var.r(obj);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = n33Var.f;
                if (d43Var2 == null) {
                    vy5.f("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new s23("No provider data returned", (byte) 2);
                }
                d43Var2.r(obj);
                return;
        }
    }
}
