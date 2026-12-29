// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class q31 implements gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t31 b;
    public final /* synthetic */ pv2 c;

    public /* synthetic */ q31(pv2 pv2Var, t31 t31Var, byte b) {
        this.a = b;
        this.c = pv2Var;
        this.b = t31Var;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        t31 t31Var = this.b;
        pv2 pv2Var = this.c;
        switch (b) {
            case 0:
                ((px) pv2Var).accept(Float.valueOf(t31Var.getTranslationY()));
                break;
            default:
                ((i62) pv2Var).accept(Float.valueOf(t31Var.getTranslationY()));
                break;
        }
    }
}
