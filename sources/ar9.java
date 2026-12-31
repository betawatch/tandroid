// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ar9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g88 b;

    public /* synthetic */ ar9(g88 g88Var, byte b) {
        this.a = b;
        this.b = g88Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        g88 g88Var = this.b;
        switch (b) {
            case 0:
                ((kt9) g88Var.b).i.post(new at9(g88Var, exc, (byte) 0));
                break;
            default:
                ((kt9) g88Var.b).i.post(new at9(g88Var, exc, (byte) 1));
                break;
        }
    }
}
