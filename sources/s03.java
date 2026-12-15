// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
