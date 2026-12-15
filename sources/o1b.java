// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1b implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ o1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // umc
    public final Object run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (v4bVar.I) {
                    return null;
                }
                my0 my0Var = v4bVar.c;
                e41.a(my0Var, new b3b(v4bVar, my0Var));
                return new m41(my0Var, v4bVar.H0);
            default:
                return v4bVar.j();
        }
    }
}
