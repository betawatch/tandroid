// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eha extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ bia d;

    public /* synthetic */ eha(bia biaVar, byte b) {
        this.c = b;
        this.d = biaVar;
    }

    @Override // mq
    public final int i(int i) {
        byte b = this.c;
        bia biaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return biaVar.B1.J;
                }
                return 1;
            case 1:
                yha yhaVar = biaVar.G1;
                return (i == yhaVar.x || i == yhaVar.y || i == yhaVar.H || i == yhaVar.J || yhaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return biaVar.C1.J;
                }
                return 1;
        }
    }
}
