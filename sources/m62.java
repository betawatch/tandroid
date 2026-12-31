// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i72 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m62(i72 i72Var, int i, byte b) {
        this.a = b;
        this.b = i72Var;
        this.c = i;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.v0(i, (jm8) obj);
                break;
            default:
                i72Var.v0(i, new om8((String) obj));
                break;
        }
    }
}
