// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m1b implements rmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ m1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override // rmc
    public final Object run() {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (t4bVar.I) {
                    return null;
                }
                my0 my0Var = t4bVar.c;
                e41.a(my0Var, new z2b(t4bVar, my0Var));
                return new m41(my0Var, t4bVar.H0);
            default:
                return t4bVar.j();
        }
    }
}
