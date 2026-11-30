// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl0 implements nl0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ trb b;

    public /* synthetic */ pl0(trb trbVar, byte b) {
        this.a = b;
        this.b = trbVar;
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        byte b = this.a;
        trb trbVar2 = this.b;
        switch (b) {
            case 0:
                if (cyd.d(wec.t0, trbVar2)) {
                    return xrb.p1(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.Je, trbVar));
                }
                return fn2.o(xrb.v0(xrb.Je, trbVar), lq7.d4);
            case 1:
                if (cyd.d(wec.t0, trbVar2)) {
                    return xrb.p1(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.Te, trbVar));
                }
                return fn2.o(xrb.v0(z ? xrb.s8 : xrb.Te, trbVar), lq7.d4);
            default:
                if (cyd.d(wec.t0, trbVar2)) {
                    return xrb.p1(oa6.e(262144) ? 0.85f : 0.76f, xrb.v0(xrb.Te, trbVar));
                }
                return fn2.o(xrb.v0(z ? xrb.s8 : xrb.Te, trbVar), lq7.d4);
        }
    }
}
