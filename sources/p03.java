// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p03 {
    public final o03 a;
    public long b;
    public boolean c;
    public final pe2 d = new pe2(this, (byte) 19);

    public p03(o03 o03Var) {
        this.a = o03Var;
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
        bm.h3(pe2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        bm.r(this.d);
    }
}
