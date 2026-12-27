// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dva extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ bwa d;

    public /* synthetic */ dva(bwa bwaVar, byte b) {
        this.c = b;
        this.d = bwaVar;
    }

    @Override // xq
    public final int i(int i) {
        byte b = this.c;
        bwa bwaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return bwaVar.B1.J;
                }
                return 1;
            case 1:
                yva yvaVar = bwaVar.G1;
                return (i == yvaVar.x || i == yvaVar.y || i == yvaVar.H || i == yvaVar.J || yvaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return bwaVar.C1.J;
                }
                return 1;
        }
    }
}
