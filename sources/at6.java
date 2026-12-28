// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class at6 extends lj2 {
    public final long s;

    public at6(h93 h93Var, n93 n93Var, dt4 dt4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(h93Var, n93Var, 1, dt4Var, i, obj, j, j2, str);
        dt4Var.getClass();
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
