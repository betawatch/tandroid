// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mg6 extends ng6 implements x96 {
    public final aa6 e;
    public final /* synthetic */ fq7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg6(fq7 fq7Var, aa6 aa6Var, lz7 lz7Var) {
        super(fq7Var, lz7Var);
        this.f = fq7Var;
        this.e = aa6Var;
    }

    @Override // x96
    public final void b(aa6 aa6Var, q96 q96Var) {
        aa6 aa6Var2 = this.e;
        r96 r96Var = aa6Var2.m().b;
        if (r96Var == r96.a) {
            this.f.h(this.a);
            return;
        }
        r96 r96Var2 = null;
        while (r96Var2 != r96Var) {
            a(e());
            r96Var2 = r96Var;
            r96Var = aa6Var2.m().b;
        }
    }

    @Override // ng6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // ng6
    public final boolean d(aa6 aa6Var) {
        return this.e == aa6Var;
    }

    @Override // ng6
    public final boolean e() {
        return this.e.m().b.compareTo(r96.d) >= 0;
    }
}
