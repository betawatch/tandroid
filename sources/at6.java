// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class at6 extends bk2 {
    public final long s;

    public at6(ca3 ca3Var, ia3 ia3Var, is4 is4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(ca3Var, ia3Var, 1, is4Var, i, obj, j, j2, str);
        is4Var.getClass();
        this.s = j3;
    }

    public long b() {
        long j = this.s;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public boolean d() {
        throw null;
    }
}
