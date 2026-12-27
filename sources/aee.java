// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aee extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ cee d;
    public final /* synthetic */ we4 e;

    public /* synthetic */ aee(cee ceeVar, we4 we4Var, byte b) {
        this.c = b;
        this.d = ceeVar;
        this.e = we4Var;
    }

    @Override // xq
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        cee ceeVar = this.d;
        we4 we4Var = this.e;
        switch (b) {
            case 0:
                zde zdeVar = (zde) we4Var;
                wde wdeVar = ceeVar.j3;
                if (wdeVar == null) {
                    return zdeVar.J;
                }
                lce G = wdeVar.G(i);
                return (G == null || (i2 = G.v) == -1) ? zdeVar.J : i2;
            default:
                zde zdeVar2 = (zde) we4Var;
                wde wdeVar2 = ceeVar.j3;
                if (wdeVar2 == null) {
                    return zdeVar2.J;
                }
                lce G2 = wdeVar2.G(i);
                return (G2 == null || (i3 = G2.v) == -1) ? zdeVar2.J : i3;
        }
    }
}
