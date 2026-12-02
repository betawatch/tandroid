// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm0 implements km0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;

    public /* synthetic */ mm0(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override // km0
    public final int l(stb stbVar, boolean z) {
        byte b = this.a;
        stb stbVar2 = this.b;
        switch (b) {
            case 0:
                if (i0e.d(ygc.t0, stbVar2)) {
                    return xtb.p1(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.Je, stbVar));
                }
                return lo2.o(xtb.v0(xtb.Je, stbVar), es7.d4);
            case 1:
                if (i0e.d(ygc.t0, stbVar2)) {
                    return xtb.p1(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.Te, stbVar));
                }
                return lo2.o(xtb.v0(z ? xtb.s8 : xtb.Te, stbVar), es7.d4);
            default:
                if (i0e.d(ygc.t0, stbVar2)) {
                    return xtb.p1(gc6.e(262144) ? 0.85f : 0.76f, xtb.v0(xtb.Te, stbVar));
                }
                return lo2.o(xtb.v0(z ? xtb.s8 : xtb.Te, stbVar), es7.d4);
        }
    }
}
