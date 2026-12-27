// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ub4 extends wb4 {
    public final sd1 c;
    public final /* synthetic */ yb4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub4(yb4 yb4Var, long j, sd1 sd1Var) {
        super(j);
        this.d = yb4Var;
        this.c = sd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // wb4
    public final String toString() {
        return super.toString() + this.c;
    }
}
