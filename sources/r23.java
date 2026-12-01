// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class r23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v23 b;
    public final /* synthetic */ z13 c;

    public /* synthetic */ r23(v23 v23Var, z13 z13Var, byte b) {
        this.a = b;
        this.b = v23Var;
        this.c = z13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        v23 v23Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = v23Var.f;
                if (l33Var != null) {
                    l33Var.a(obj);
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = v23Var.f;
                if (l33Var2 == null) {
                    uu5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new y13("No provider data returned", (byte) 2);
                }
                l33Var2.a(obj);
                return;
        }
    }
}
