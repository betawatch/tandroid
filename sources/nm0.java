// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm0 implements lm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;

    public /* synthetic */ nm0(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        byte b = this.a;
        stb stbVar2 = this.b;
        switch (b) {
            case 0:
                if (h0e.d(ygc.t0, stbVar2)) {
                    return wtb.p1(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.Je, stbVar));
                }
                return mo2.o(wtb.v0(wtb.Je, stbVar), es7.d4);
            case 1:
                if (h0e.d(ygc.t0, stbVar2)) {
                    return wtb.p1(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.Te, stbVar));
                }
                return mo2.o(wtb.v0(z ? wtb.s8 : wtb.Te, stbVar), es7.d4);
            default:
                if (h0e.d(ygc.t0, stbVar2)) {
                    return wtb.p1(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.Te, stbVar));
                }
                return mo2.o(wtb.v0(z ? wtb.s8 : wtb.Te, stbVar), es7.d4);
        }
    }
}
