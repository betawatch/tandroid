// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm0 implements lm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hvb b;

    public /* synthetic */ nm0(hvb hvbVar, byte b) {
        this.a = b;
        this.b = hvbVar;
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        byte b = this.a;
        hvb hvbVar2 = this.b;
        switch (b) {
            case 0:
                if (x1e.d(nic.t0, hvbVar2)) {
                    return lvb.p1(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.Je, hvbVar));
                }
                return mo2.o(lvb.v0(lvb.Je, hvbVar), rt7.d4);
            case 1:
                if (x1e.d(nic.t0, hvbVar2)) {
                    return lvb.p1(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.Te, hvbVar));
                }
                return mo2.o(lvb.v0(z ? lvb.s8 : lvb.Te, hvbVar), rt7.d4);
            default:
                if (x1e.d(nic.t0, hvbVar2)) {
                    return lvb.p1(rc6.e(262144) ? 0.85f : 0.76f, lvb.v0(lvb.Te, hvbVar));
                }
                return mo2.o(lvb.v0(z ? lvb.s8 : lvb.Te, hvbVar), rt7.d4);
        }
    }
}
