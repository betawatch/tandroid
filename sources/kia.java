// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kia extends xo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ jja d;

    public /* synthetic */ kia(jja jjaVar, byte b) {
        this.c = b;
        this.d = jjaVar;
    }

    @Override // xo
    public final int i(int i) {
        byte b = this.c;
        jja jjaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return jjaVar.y1.J;
                }
                return 1;
            case 1:
                gja gjaVar = jjaVar.D1;
                return (i == gjaVar.x || i == gjaVar.y || i == gjaVar.E || i == gjaVar.G || gjaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return jjaVar.z1.J;
                }
                return 1;
        }
    }
}
