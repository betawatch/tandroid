// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class osc extends zp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ qsc d;
    public final /* synthetic */ zd4 e;

    public /* synthetic */ osc(qsc qscVar, zd4 zd4Var, byte b) {
        this.c = b;
        this.d = qscVar;
        this.e = zd4Var;
    }

    @Override // zp
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        qsc qscVar = this.d;
        zd4 zd4Var = this.e;
        switch (b) {
            case 0:
                nsc nscVar = (nsc) zd4Var;
                ksc kscVar = qscVar.k3;
                if (kscVar == null) {
                    return nscVar.J;
                }
                zqc G = kscVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? nscVar.J : i2;
            default:
                nsc nscVar2 = (nsc) zd4Var;
                ksc kscVar2 = qscVar.k3;
                if (kscVar2 == null) {
                    return nscVar2.J;
                }
                zqc G2 = kscVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? nscVar2.J : i3;
        }
    }
}
