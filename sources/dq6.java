// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class dq6 extends gj2 {
    public final long s;

    public dq6(g93 g93Var, m93 m93Var, cr4 cr4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(g93Var, m93Var, 1, cr4Var, i, obj, j, j2, str);
        cr4Var.getClass();
        this.s = j3;
    }

    public long b() {
        long j = this.s;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public boolean c() {
        throw null;
    }
}
