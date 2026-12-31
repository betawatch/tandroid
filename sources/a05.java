// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a05 implements qu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d05 b;

    public /* synthetic */ a05(d05 d05Var, byte b) {
        this.a = b;
        this.b = d05Var;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                d05Var.b(f / 1000.0f);
                break;
            default:
                d05Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
