// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class kp6 extends ti2 {
    public final long s;

    public kp6(n83 n83Var, t83 t83Var, jq4 jq4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(n83Var, t83Var, 1, jq4Var, i, obj, j, j2, str);
        jq4Var.getClass();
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
