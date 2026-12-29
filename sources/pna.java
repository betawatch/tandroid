// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pna extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ noa d;

    public /* synthetic */ pna(noa noaVar, byte b) {
        this.c = b;
        this.d = noaVar;
    }

    @Override // kq
    public final int i(int i) {
        byte b = this.c;
        noa noaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return noaVar.B1.J;
                }
                return 1;
            case 1:
                koa koaVar = noaVar.G1;
                return (i == koaVar.x || i == koaVar.y || i == koaVar.H || i == koaVar.J || koaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return noaVar.C1.J;
                }
                return 1;
        }
    }
}
