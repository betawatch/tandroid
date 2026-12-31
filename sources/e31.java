// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class e31 implements qu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h31 b;
    public final /* synthetic */ au2 c;

    public /* synthetic */ e31(au2 au2Var, h31 h31Var, byte b) {
        this.a = b;
        this.c = au2Var;
        this.b = h31Var;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        h31 h31Var = this.b;
        au2 au2Var = this.c;
        switch (b) {
            case 0:
                ((lx) au2Var).accept(Float.valueOf(h31Var.getTranslationY()));
                break;
            default:
                ((e52) au2Var).accept(Float.valueOf(h31Var.getTranslationY()));
                break;
        }
    }
}
