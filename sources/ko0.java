// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko0 implements io0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ krd b;

    public /* synthetic */ ko0(krd krdVar, byte b) {
        this.a = b;
        this.b = krdVar;
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        byte b = this.a;
        krd krdVar2 = this.b;
        switch (b) {
            case 0:
                if (r1g.d(mfe.w0, krdVar2)) {
                    return ord.q1(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.De, krdVar));
                }
                return gr2.p(ord.u0(ord.De, krdVar), e38.d4);
            case 1:
                if (r1g.d(mfe.w0, krdVar2)) {
                    return ord.q1(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.Ne, krdVar));
                }
                return gr2.p(ord.u0(z ? ord.m8 : ord.Ne, krdVar), e38.d4);
            default:
                if (r1g.d(mfe.w0, krdVar2)) {
                    return ord.E(ord.q1(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.Ne, krdVar)), krdVar);
                }
                return ord.E(gr2.p(ord.u0(z ? ord.m8 : ord.Ne, krdVar), e38.d4), krdVar);
        }
    }
}
