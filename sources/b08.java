// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e08 b;
    public final /* synthetic */ cba c;
    public final /* synthetic */ String d;

    public /* synthetic */ b08(e08 e08Var, cba cbaVar, String str, byte b) {
        this.a = b;
        this.b = e08Var;
        this.c = cbaVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cba cbaVar = this.c;
        e08 e08Var = this.b;
        switch (b) {
            case 0:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(e08Var.a).i(on6.M0(2131742718, null)).j();
                break;
            case 1:
                e08Var.getClass();
                cbaVar.dismiss();
                cm.g("@".concat(str));
                d51.b0(e08Var.a).i(on6.M0(2131743187, null)).j();
                break;
            case 2:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(e08Var.a).i(on6.M0(2131752528, null)).j();
                break;
            default:
                cbaVar.dismiss();
                cm.g(str);
                d51.b0(e08Var.a).i(on6.M0(2131745941, null)).j();
                break;
        }
    }
}
