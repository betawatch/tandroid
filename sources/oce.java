// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oce extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ qce d;
    public final /* synthetic */ ve4 e;

    public /* synthetic */ oce(qce qceVar, ve4 ve4Var, byte b) {
        this.c = b;
        this.d = qceVar;
        this.e = ve4Var;
    }

    @Override // xq
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        qce qceVar = this.d;
        ve4 ve4Var = this.e;
        switch (b) {
            case 0:
                nce nceVar = (nce) ve4Var;
                kce kceVar = qceVar.j3;
                if (kceVar == null) {
                    return nceVar.J;
                }
                zae G = kceVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? nceVar.J : i2;
            default:
                nce nceVar2 = (nce) ve4Var;
                kce kceVar2 = qceVar.j3;
                if (kceVar2 == null) {
                    return nceVar2.J;
                }
                zae G2 = kceVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? nceVar2.J : i3;
        }
    }
}
