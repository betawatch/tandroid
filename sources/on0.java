// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements mn0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ule b;

    public /* synthetic */ on0(ule uleVar, byte b) {
        this.a = b;
        this.b = uleVar;
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        byte b = this.a;
        ule uleVar2 = this.b;
        switch (b) {
            case 0:
                if (awg.d(t9f.w0, uleVar2)) {
                    return yle.q1(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.De, uleVar));
                }
                return so2.p(yle.u0(yle.De, uleVar), ex7.d4);
            case 1:
                if (awg.d(t9f.w0, uleVar2)) {
                    return yle.q1(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.Ne, uleVar));
                }
                return so2.p(yle.u0(z ? yle.m8 : yle.Ne, uleVar), ex7.d4);
            default:
                if (awg.d(t9f.w0, uleVar2)) {
                    return yle.E(yle.q1(tuh.e(262144) ? 0.85f : 0.76f, yle.u0(yle.Ne, uleVar)), uleVar);
                }
                return yle.E(so2.p(yle.u0(z ? yle.m8 : yle.Ne, uleVar), ex7.d4), uleVar);
        }
    }
}
