// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm0 implements km0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rtb b;

    public /* synthetic */ mm0(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override // km0
    public final int l(rtb rtbVar, boolean z) {
        byte b = this.a;
        rtb rtbVar2 = this.b;
        switch (b) {
            case 0:
                if (h0e.d(xgc.t0, rtbVar2)) {
                    return wtb.p1(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.Je, rtbVar));
                }
                return lo2.o(wtb.v0(wtb.Je, rtbVar), ds7.d4);
            case 1:
                if (h0e.d(xgc.t0, rtbVar2)) {
                    return wtb.p1(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.Te, rtbVar));
                }
                return lo2.o(wtb.v0(z ? wtb.s8 : wtb.Te, rtbVar), ds7.d4);
            default:
                if (h0e.d(xgc.t0, rtbVar2)) {
                    return wtb.p1(fc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.Te, rtbVar));
                }
                return lo2.o(wtb.v0(z ? wtb.s8 : wtb.Te, rtbVar), ds7.d4);
        }
    }
}
