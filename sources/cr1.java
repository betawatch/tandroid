// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cr1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wu1 wu1Var = ((dr1) obj).b;
                if (i > 0 && wu1Var.getParentActivity() != null) {
                    j41.b0(wu1Var).m(this.b ? i41.K : i41.M, i, 0, 0, wu1Var.Na).j();
                    break;
                }
                break;
            default:
                t41 t41Var = (t41) obj;
                wu1 wu1Var2 = ((dr1) t41Var.c).b;
                if (i < 50) {
                    wu1Var2.Sa(wu1Var2.w4, true);
                    break;
                } else {
                    iqb iqbVar = wu1Var2.e;
                    s8d s8dVar = wu1Var2.f;
                    boolean z = this.b;
                    sk.r(wu1Var2, true, iqbVar, s8dVar, false, false, false, z, new xc1(t41Var, z));
                    break;
                }
        }
    }
}
