// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class n63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r63 b;
    public final /* synthetic */ v53 c;

    public /* synthetic */ n63(r63 r63Var, v53 v53Var, byte b) {
        this.a = b;
        this.b = r63Var;
        this.c = v53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        r63 r63Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = r63Var.f;
                if (i73Var != null) {
                    i73Var.b(obj);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = r63Var.f;
                if (i73Var2 == null) {
                    q46.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new u53("No provider data returned", (byte) 2);
                }
                i73Var2.b(obj);
                return;
        }
    }
}
