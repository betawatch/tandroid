// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am0 implements yl0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysb b;

    public /* synthetic */ am0(ysb ysbVar, byte b) {
        this.a = b;
        this.b = ysbVar;
    }

    @Override // yl0
    public final int l(ysb ysbVar, boolean z) {
        byte b = this.a;
        ysb ysbVar2 = this.b;
        switch (b) {
            case 0:
                if (hzd.d(bgc.t0, ysbVar2)) {
                    return ctb.p1(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.Je, ysbVar));
                }
                return yn2.o(ctb.v0(ctb.Je, ysbVar), nr7.d4);
            case 1:
                if (hzd.d(bgc.t0, ysbVar2)) {
                    return ctb.p1(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.Te, ysbVar));
                }
                return yn2.o(ctb.v0(z ? ctb.s8 : ctb.Te, ysbVar), nr7.d4);
            default:
                if (hzd.d(bgc.t0, ysbVar2)) {
                    return ctb.p1(mb6.e(262144) ? 0.85f : 0.76f, ctb.v0(ctb.Te, ysbVar));
                }
                return yn2.o(ctb.v0(z ? ctb.s8 : ctb.Te, ysbVar), nr7.d4);
        }
    }
}
