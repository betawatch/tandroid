// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1b implements imc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ i1b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // imc
    public final Object run() {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (p4bVar.I) {
                    return null;
                }
                my0 my0Var = p4bVar.c;
                e41.a(my0Var, new v2b(p4bVar, my0Var));
                return new m41(my0Var, p4bVar.H0);
            default:
                return p4bVar.j();
        }
    }
}
