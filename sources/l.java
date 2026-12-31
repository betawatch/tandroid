// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;
    public final /* synthetic */ z0 c;

    public /* synthetic */ l(a1 a1Var, z0 z0Var, byte b) {
        this.a = b;
        this.b = a1Var;
        this.c = z0Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        z0 z0Var = this.c;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                if (a1Var.o2 != null) {
                    z0Var.c(0, true);
                    a1Var.m1(null);
                    break;
                }
                break;
            default:
                ikb ikbVar = (ikb) obj;
                if (a1Var.o2 != ikbVar) {
                    z0Var.d(ikbVar, true);
                    a1Var.m1(ikbVar);
                    break;
                }
                break;
        }
    }
}
