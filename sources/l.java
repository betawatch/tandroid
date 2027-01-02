// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;
    public final /* synthetic */ z0 c;

    public /* synthetic */ l(a1 a1Var, z0 z0Var, byte b) {
        this.a = b;
        this.b = a1Var;
        this.c = z0Var;
    }

    @Override // xjf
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
                afb afbVar = (afb) obj;
                if (a1Var.o2 != afbVar) {
                    z0Var.d(afbVar, true);
                    a1Var.m1(afbVar);
                    break;
                }
                break;
        }
    }
}
