// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class i33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p23 b;
    public final /* synthetic */ by4 c;

    public /* synthetic */ i33(p23 p23Var, by4 by4Var, byte b) {
        this.a = b;
        this.b = p23Var;
        this.c = by4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p23 p23Var = this.b;
        switch (b) {
            case 0:
                p23Var.f(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new ay4("No provider data returned", (byte) 2);
                }
                p23Var.f(obj);
                break;
            default:
                p23Var.f(obj);
                break;
        }
    }
}
