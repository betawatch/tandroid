// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jia extends xo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ ija d;

    public /* synthetic */ jia(ija ijaVar, byte b) {
        this.c = b;
        this.d = ijaVar;
    }

    @Override // xo
    public final int i(int i) {
        byte b = this.c;
        ija ijaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ijaVar.y1.J;
                }
                return 1;
            case 1:
                fja fjaVar = ijaVar.D1;
                return (i == fjaVar.x || i == fjaVar.y || i == fjaVar.E || i == fjaVar.G || fjaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return ijaVar.z1.J;
                }
                return 1;
        }
    }
}
