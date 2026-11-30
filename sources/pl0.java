// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl0 implements nl0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kqb b;

    public /* synthetic */ pl0(kqb kqbVar, byte b) {
        this.a = b;
        this.b = kqbVar;
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        byte b = this.a;
        kqb kqbVar2 = this.b;
        switch (b) {
            case 0:
                if (awd.d(pdc.t0, kqbVar2)) {
                    return pqb.p1(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.Je, kqbVar));
                }
                return en2.o(pqb.v0(pqb.Je, kqbVar), ep7.d4);
            case 1:
                if (awd.d(pdc.t0, kqbVar2)) {
                    return pqb.p1(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.Te, kqbVar));
                }
                return en2.o(pqb.v0(z ? pqb.s8 : pqb.Te, kqbVar), ep7.d4);
            default:
                if (awd.d(pdc.t0, kqbVar2)) {
                    return pqb.p1(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.Te, kqbVar));
                }
                return en2.o(pqb.v0(z ? pqb.s8 : pqb.Te, kqbVar), ep7.d4);
        }
    }
}
