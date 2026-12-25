// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lva extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ jwa d;

    public /* synthetic */ lva(jwa jwaVar, byte b) {
        this.c = b;
        this.d = jwaVar;
    }

    @Override // zq
    public final int i(int i) {
        byte b = this.c;
        jwa jwaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return jwaVar.B1.J;
                }
                return 1;
            case 1:
                gwa gwaVar = jwaVar.G1;
                return (i == gwaVar.x || i == gwaVar.y || i == gwaVar.H || i == gwaVar.J || gwaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return jwaVar.C1.J;
                }
                return 1;
        }
    }
}
