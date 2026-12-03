// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
