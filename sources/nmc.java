// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nmc extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ pmc d;
    public final /* synthetic */ ma4 e;

    public /* synthetic */ nmc(pmc pmcVar, ma4 ma4Var, byte b) {
        this.c = b;
        this.d = pmcVar;
        this.e = ma4Var;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        pmc pmcVar = this.d;
        ma4 ma4Var = this.e;
        switch (b) {
            case 0:
                mmc mmcVar = (mmc) ma4Var;
                jmc jmcVar = pmcVar.g3;
                if (jmcVar == null) {
                    return mmcVar.J;
                }
                ykc G = jmcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? mmcVar.J : i2;
            default:
                mmc mmcVar2 = (mmc) ma4Var;
                jmc jmcVar2 = pmcVar.g3;
                if (jmcVar2 == null) {
                    return mmcVar2.J;
                }
                ykc G2 = jmcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? mmcVar2.J : i3;
        }
    }
}
