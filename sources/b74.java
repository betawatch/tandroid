// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b74 extends d74 {
    public final vb1 c;
    public final /* synthetic */ f74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b74(f74 f74Var, long j, vb1 vb1Var) {
        super(j);
        this.d = f74Var;
        this.c = vb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // d74
    public final String toString() {
        return super.toString() + this.c;
    }
}
