// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class s03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w03 b;
    public final /* synthetic */ c03 c;

    public /* synthetic */ s03(w03 w03Var, c03 c03Var, byte b) {
        this.a = b;
        this.b = w03Var;
        this.c = c03Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        w03 w03Var = this.b;
        switch (b) {
            case 0:
                l13 l13Var = w03Var.f;
                if (l13Var != null) {
                    l13Var.B(obj);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            default:
                l13 l13Var2 = w03Var.f;
                if (l13Var2 == null) {
                    mt5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new b03("No provider data returned", (byte) 2);
                }
                l13Var2.B(obj);
                return;
        }
    }
}
