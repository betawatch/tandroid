// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lp6 extends ti2 {
    public final long s;

    public lp6(n83 n83Var, t83 t83Var, kq4 kq4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(n83Var, t83Var, 1, kq4Var, i, obj, j, j2, str);
        kq4Var.getClass();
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
