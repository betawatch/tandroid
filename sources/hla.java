// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hla extends xp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ gma d;

    public /* synthetic */ hla(gma gmaVar, byte b) {
        this.c = b;
        this.d = gmaVar;
    }

    @Override // xp
    public final int i(int i) {
        byte b = this.c;
        gma gmaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return gmaVar.y1.J;
                }
                return 1;
            case 1:
                dma dmaVar = gmaVar.D1;
                return (i == dmaVar.x || i == dmaVar.y || i == dmaVar.E || i == dmaVar.G || dmaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return gmaVar.z1.J;
                }
                return 1;
        }
    }
}
