// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class in0 implements gn0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wue b;

    public /* synthetic */ in0(wue wueVar, byte b) {
        this.a = b;
        this.b = wueVar;
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        byte b = this.a;
        wue wueVar2 = this.b;
        switch (b) {
            case 0:
                if (u3h.d(zhf.w0, wueVar2)) {
                    return ave.q1(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.De, wueVar));
                }
                return en2.p(ave.u0(ave.De, wueVar), ws7.d4);
            case 1:
                if (u3h.d(zhf.w0, wueVar2)) {
                    return ave.q1(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.Ne, wueVar));
                }
                return en2.p(ave.u0(z ? ave.m8 : ave.Ne, wueVar), ws7.d4);
            default:
                if (u3h.d(zhf.w0, wueVar2)) {
                    return ave.E(ave.q1(a3i.e(262144) ? 0.85f : 0.76f, ave.u0(ave.Ne, wueVar)), wueVar);
                }
                return ave.E(en2.p(ave.u0(z ? ave.m8 : ave.Ne, wueVar), ws7.d4), wueVar);
        }
    }
}
