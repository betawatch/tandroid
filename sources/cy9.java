// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cy9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k59 b;

    public /* synthetic */ cy9(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                ((c0a) k59Var.b).i.post(new sz9(k59Var, exc, (byte) 0));
                break;
            default:
                ((c0a) k59Var.b).i.post(new sz9(k59Var, exc, (byte) 1));
                break;
        }
    }
}
