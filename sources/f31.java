// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class f31 implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i31 b;
    public final /* synthetic */ tv2 c;

    public /* synthetic */ f31(tv2 tv2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = tv2Var;
        this.b = i31Var;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        i31 i31Var = this.b;
        tv2 tv2Var = this.c;
        switch (b) {
            case 0:
                ((cx) tv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                break;
            default:
                ((p62) tv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                break;
        }
    }
}
