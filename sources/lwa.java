// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lwa extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ jxa d;

    public /* synthetic */ lwa(jxa jxaVar, byte b) {
        this.c = b;
        this.d = jxaVar;
    }

    @Override // zq
    public final int i(int i) {
        byte b = this.c;
        jxa jxaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return jxaVar.B1.J;
                }
                return 1;
            case 1:
                gxa gxaVar = jxaVar.G1;
                return (i == gxaVar.x || i == gxaVar.y || i == gxaVar.H || i == gxaVar.J || gxaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return jxaVar.C1.J;
                }
                return 1;
        }
    }
}
