// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nq2 extends pq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ rq2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nq2(rq2 rq2Var, byte b) {
        super(rq2Var);
        this.f = b;
        this.h = rq2Var;
    }

    @Override // pq2
    public final Object a(int i) {
        byte b = this.f;
        rq2 rq2Var = this.h;
        switch (b) {
            case 0:
                return rq2Var.g(i);
            case 1:
                return new qq2(rq2Var, i);
            default:
                return rq2Var.l(i);
        }
    }
}
