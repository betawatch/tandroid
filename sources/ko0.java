// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko0 implements io0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqd b;

    public /* synthetic */ ko0(bqd bqdVar, byte b) {
        this.a = b;
        this.b = bqdVar;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        byte b = this.a;
        bqd bqdVar2 = this.b;
        switch (b) {
            case 0:
                if (d0g.d(aee.w0, bqdVar2)) {
                    return fqd.q1(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.De, bqdVar));
                }
                return fr2.p(fqd.u0(fqd.De, bqdVar), q28.d4);
            case 1:
                if (d0g.d(aee.w0, bqdVar2)) {
                    return fqd.q1(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.Ne, bqdVar));
                }
                return fr2.p(fqd.u0(z ? fqd.m8 : fqd.Ne, bqdVar), q28.d4);
            default:
                if (d0g.d(aee.w0, bqdVar2)) {
                    return fqd.E(fqd.q1(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.Ne, bqdVar)), bqdVar);
                }
                return fqd.E(fr2.p(fqd.u0(z ? fqd.m8 : fqd.Ne, bqdVar), q28.d4), bqdVar);
        }
    }
}
