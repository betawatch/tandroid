// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class v13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z13 b;
    public final /* synthetic */ e13 c;

    public /* synthetic */ v13(z13 z13Var, e13 e13Var, byte b) {
        this.a = b;
        this.b = z13Var;
        this.c = e13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        z13 z13Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = z13Var.f;
                if (p23Var != null) {
                    p23Var.f(obj);
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var2 = z13Var.f;
                if (p23Var2 == null) {
                    lv5.f("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new d13("No provider data returned", (byte) 2);
                }
                p23Var2.f(obj);
                return;
        }
    }
}
