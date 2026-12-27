// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dwa extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ bxa d;

    public /* synthetic */ dwa(bxa bxaVar, byte b) {
        this.c = b;
        this.d = bxaVar;
    }

    @Override // xq
    public final int i(int i) {
        byte b = this.c;
        bxa bxaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return bxaVar.B1.J;
                }
                return 1;
            case 1:
                ywa ywaVar = bxaVar.G1;
                return (i == ywaVar.x || i == ywaVar.y || i == ywaVar.H || i == ywaVar.J || ywaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return bxaVar.C1.J;
                }
                return 1;
        }
    }
}
