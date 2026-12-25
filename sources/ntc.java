// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ntc extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ ptc d;
    public final /* synthetic */ bf4 e;

    public /* synthetic */ ntc(ptc ptcVar, bf4 bf4Var, byte b) {
        this.c = b;
        this.d = ptcVar;
        this.e = bf4Var;
    }

    @Override // zq
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ptc ptcVar = this.d;
        bf4 bf4Var = this.e;
        switch (b) {
            case 0:
                mtc mtcVar = (mtc) bf4Var;
                jtc jtcVar = ptcVar.j3;
                if (jtcVar == null) {
                    return mtcVar.J;
                }
                yrc G = jtcVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? mtcVar.J : i2;
            default:
                mtc mtcVar2 = (mtc) bf4Var;
                jtc jtcVar2 = ptcVar.j3;
                if (jtcVar2 == null) {
                    return mtcVar2.J;
                }
                yrc G2 = jtcVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? mtcVar2.J : i3;
        }
    }
}
