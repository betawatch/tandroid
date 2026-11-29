// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm0 implements nm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqb b;

    public /* synthetic */ pm0(wqb wqbVar, byte b) {
        this.a = b;
        this.b = wqbVar;
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        byte b = this.a;
        wqb wqbVar2 = this.b;
        switch (b) {
            case 0:
                if (swd.d(aec.t0, wqbVar2)) {
                    return brb.p1(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.Je, wqbVar));
                }
                return co2.p(brb.v0(brb.Je, wqbVar), op7.d4);
            case 1:
                if (swd.d(aec.t0, wqbVar2)) {
                    return brb.p1(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.Te, wqbVar));
                }
                return co2.p(brb.v0(z ? brb.s8 : brb.Te, wqbVar), op7.d4);
            default:
                if (swd.d(aec.t0, wqbVar2)) {
                    return brb.p1(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.Te, wqbVar));
                }
                return co2.p(brb.v0(z ? brb.s8 : brb.Te, wqbVar), op7.d4);
        }
    }
}
