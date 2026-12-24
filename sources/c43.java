// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class c43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g43 b;
    public final /* synthetic */ l33 c;

    public /* synthetic */ c43(g43 g43Var, l33 l33Var, byte b) {
        this.a = b;
        this.b = g43Var;
        this.c = l33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        g43 g43Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = g43Var.f;
                if (w43Var != null) {
                    w43Var.b(obj);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = g43Var.f;
                if (w43Var2 == null) {
                    ry5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new k33("No provider data returned", (byte) 2);
                }
                w43Var2.b(obj);
                return;
        }
    }
}
