// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class l33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p33 b;
    public final /* synthetic */ t23 c;

    public /* synthetic */ l33(p33 p33Var, t23 t23Var, byte b) {
        this.a = b;
        this.b = p33Var;
        this.c = t23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p33 p33Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = p33Var.f;
                if (f43Var != null) {
                    f43Var.a(obj);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = p33Var.f;
                if (f43Var2 == null) {
                    qv5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new s23("No provider data returned", (byte) 2);
                }
                f43Var2.a(obj);
                return;
        }
    }
}
