// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fga extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ dha d;

    public /* synthetic */ fga(dha dhaVar, byte b) {
        this.c = b;
        this.d = dhaVar;
    }

    @Override // yp
    public final int i(int i) {
        byte b = this.c;
        dha dhaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return dhaVar.C1.J;
                }
                return 1;
            case 1:
                aha ahaVar = dhaVar.H1;
                return (i == ahaVar.x || i == ahaVar.y || i == ahaVar.E || i == ahaVar.G || ahaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return dhaVar.D1.J;
                }
                return 1;
        }
    }
}
