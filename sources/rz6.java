// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rz6 extends fm2 {
    public final long s;

    public rz6(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(kc3Var, qc3Var, 1, gx4Var, i, obj, j, j2, str);
        gx4Var.getClass();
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
