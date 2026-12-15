// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s03 {
    public final r03 a;
    public long b;
    public boolean c;
    public final pe2 d = new pe2(this, (byte) 19);

    public s03(r03 r03Var) {
        this.a = r03Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        pe2 pe2Var = this.d;
        bm.r(pe2Var);
        bm.g3(pe2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        bm.r(this.d);
    }
}
