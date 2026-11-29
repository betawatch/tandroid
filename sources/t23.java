// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class t23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x23 b;
    public final /* synthetic */ b23 c;

    public /* synthetic */ t23(x23 x23Var, b23 b23Var, byte b) {
        this.a = b;
        this.b = x23Var;
        this.c = b23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        x23 x23Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = x23Var.f;
                if (o33Var != null) {
                    o33Var.a(obj);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = x23Var.f;
                if (o33Var2 == null) {
                    pt5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new a23("No provider data returned", (byte) 2);
                }
                o33Var2.a(obj);
                return;
        }
    }
}
