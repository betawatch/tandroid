// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
