// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements mn0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wie b;

    public /* synthetic */ on0(wie wieVar, byte b) {
        this.a = b;
        this.b = wieVar;
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        byte b = this.a;
        wie wieVar2 = this.b;
        switch (b) {
            case 0:
                if (ksg.d(b6f.w0, wieVar2)) {
                    return aje.q1(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.De, wieVar));
                }
                return ro2.p(aje.u0(aje.De, wieVar), yv7.d4);
            case 1:
                if (ksg.d(b6f.w0, wieVar2)) {
                    return aje.q1(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.Ne, wieVar));
                }
                return ro2.p(aje.u0(z ? aje.m8 : aje.Ne, wieVar), yv7.d4);
            default:
                if (ksg.d(b6f.w0, wieVar2)) {
                    return aje.E(aje.q1(crh.e(262144) ? 0.85f : 0.76f, aje.u0(aje.Ne, wieVar)), wieVar);
                }
                return aje.E(ro2.p(aje.u0(z ? aje.m8 : aje.Ne, wieVar), yv7.d4), wieVar);
        }
    }
}
