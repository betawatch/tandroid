// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j54 extends l54 {
    public final xa1 c;
    public final /* synthetic */ n54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j54(n54 n54Var, long j, xa1 xa1Var) {
        super(j);
        this.d = n54Var;
        this.c = xa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // l54
    public final String toString() {
        return super.toString() + this.c;
    }
}
