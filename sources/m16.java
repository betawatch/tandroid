// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m16 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh8 b;

    public /* synthetic */ m16(oh8 oh8Var, byte b) {
        this.a = b;
        this.b = oh8Var;
    }

    @Override // au2
    public final void accept(Object obj) {
        byte b = this.a;
        oh8 oh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                oh8Var.g0(num);
                break;
            default:
                oh8Var.f0(num);
                break;
        }
    }
}
