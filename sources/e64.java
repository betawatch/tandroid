// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e64 extends g64 {
    public final xb1 c;
    public final /* synthetic */ i64 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e64(i64 i64Var, long j, xb1 xb1Var) {
        super(j);
        this.d = i64Var;
        this.c = xb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // g64
    public final String toString() {
        return super.toString() + this.c;
    }
}
