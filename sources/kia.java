// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
