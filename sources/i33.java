// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class i33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m33 b;
    public final /* synthetic */ s23 c;

    public /* synthetic */ i33(m33 m33Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = m33Var;
        this.c = s23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        m33 m33Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = m33Var.f;
                if (c43Var != null) {
                    c43Var.r(obj);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = m33Var.f;
                if (c43Var2 == null) {
                    uy5.f("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new r23("No provider data returned", (byte) 2);
                }
                c43Var2.r(obj);
                return;
        }
    }
}
