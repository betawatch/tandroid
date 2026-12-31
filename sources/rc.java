// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rc implements mb6, zt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ rc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // zt2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        yl8 yl8Var = (yl8) obj;
        switch (b) {
            case 3:
                yl8Var.c(f);
                break;
            default:
                yl8Var.R(f);
                break;
        }
    }

    @Override // mb6
    public final void invoke(Object obj) {
        ((ll8) obj).q(this.b);
    }
}
