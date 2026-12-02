// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class g64 extends i64 {
    public final jb1 c;
    public final /* synthetic */ k64 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g64(k64 k64Var, long j, jb1 jb1Var) {
        super(j);
        this.d = k64Var;
        this.c = jb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // i64
    public final String toString() {
        return super.toString() + this.c;
    }
}
