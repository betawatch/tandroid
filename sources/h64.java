// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h64 extends j64 {
    public final jb1 c;
    public final /* synthetic */ l64 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h64(l64 l64Var, long j, jb1 jb1Var) {
        super(j);
        this.d = l64Var;
        this.c = jb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // j64
    public final String toString() {
        return super.toString() + this.c;
    }
}
