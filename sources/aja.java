// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class aja extends lp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ zja d;

    public /* synthetic */ aja(zja zjaVar, byte b) {
        this.c = b;
        this.d = zjaVar;
    }

    @Override // lp
    public final int i(int i) {
        byte b = this.c;
        zja zjaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return zjaVar.y1.J;
                }
                return 1;
            case 1:
                wja wjaVar = zjaVar.D1;
                return (i == wjaVar.x || i == wjaVar.y || i == wjaVar.E || i == wjaVar.G || wjaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return zjaVar.z1.J;
                }
                return 1;
        }
    }
}
