// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm0 implements qm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nvb b;

    public /* synthetic */ sm0(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        byte b = this.a;
        nvb nvbVar2 = this.b;
        switch (b) {
            case 0:
                if (c2e.d(uic.t0, nvbVar2)) {
                    return svb.r1(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.Je, nvbVar));
                }
                return qo2.o(svb.w0(svb.Je, nvbVar), yt7.d4);
            case 1:
                if (c2e.d(uic.t0, nvbVar2)) {
                    return svb.r1(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.Te, nvbVar));
                }
                return qo2.o(svb.w0(z ? svb.s8 : svb.Te, nvbVar), yt7.d4);
            default:
                if (c2e.d(uic.t0, nvbVar2)) {
                    return svb.r1(wc6.e(262144) ? 0.85f : 0.76f, svb.w0(svb.Te, nvbVar));
                }
                return qo2.o(svb.w0(z ? svb.s8 : svb.Te, nvbVar), yt7.d4);
        }
    }
}
