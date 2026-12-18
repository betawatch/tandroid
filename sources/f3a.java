// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f3a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf9 b;

    public /* synthetic */ f3a(pf9 pf9Var, byte b) {
        this.a = b;
        this.b = pf9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        pf9 pf9Var = this.b;
        switch (b) {
            case 0:
                ((r5a) pf9Var.b).i.post(new g5a(pf9Var, exc, (byte) 0));
                break;
            default:
                ((r5a) pf9Var.b).i.post(new g5a(pf9Var, exc, (byte) 1));
                break;
        }
    }
}
