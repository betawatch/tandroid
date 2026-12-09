// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ola extends xp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ nma d;

    public /* synthetic */ ola(nma nmaVar, byte b) {
        this.c = b;
        this.d = nmaVar;
    }

    @Override // xp
    public final int i(int i) {
        byte b = this.c;
        nma nmaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return nmaVar.y1.J;
                }
                return 1;
            case 1:
                kma kmaVar = nmaVar.D1;
                return (i == kmaVar.x || i == kmaVar.y || i == kmaVar.E || i == kmaVar.G || kmaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return nmaVar.z1.J;
                }
                return 1;
        }
    }
}
