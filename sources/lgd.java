// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lgd extends pq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ rq2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lgd(rq2 rq2Var, byte b) {
        super(rq2Var, (char) 0);
        this.f = b;
        this.h = rq2Var;
    }

    @Override // pq2
    public final Object b(int i) {
        byte b = this.f;
        rq2 rq2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = rq2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new khd(rq2Var, i);
            default:
                Object[] objArr2 = rq2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
