// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kz6 extends xl2 {
    public final long s;

    public kz6(dc3 dc3Var, jc3 jc3Var, bx4 bx4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(dc3Var, jc3Var, 1, bx4Var, i, obj, j, j2, str);
        bx4Var.getClass();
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
