// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class c74 extends e74 {
    public final wb1 c;
    public final /* synthetic */ g74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c74(g74 g74Var, long j, wb1 wb1Var) {
        super(j);
        this.d = g74Var;
        this.c = wb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // e74
    public final String toString() {
        return super.toString() + this.c;
    }
}
