// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1b implements pmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ l1b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override // pmc
    public final Object run() {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                if (s4bVar.I) {
                    return null;
                }
                my0 my0Var = s4bVar.c;
                e41.a(my0Var, new y2b(s4bVar, my0Var));
                return new m41(my0Var, s4bVar.H0);
            default:
                return s4bVar.j();
        }
    }
}
