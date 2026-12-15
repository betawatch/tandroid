// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kg6 extends lg6 implements v96 {
    public final y96 e;
    public final /* synthetic */ dq7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg6(dq7 dq7Var, y96 y96Var, jz7 jz7Var) {
        super(dq7Var, jz7Var);
        this.f = dq7Var;
        this.e = y96Var;
    }

    @Override // v96
    public final void b(y96 y96Var, o96 o96Var) {
        y96 y96Var2 = this.e;
        p96 p96Var = y96Var2.m().b;
        if (p96Var == p96.a) {
            this.f.h(this.a);
            return;
        }
        p96 p96Var2 = null;
        while (p96Var2 != p96Var) {
            a(e());
            p96Var2 = p96Var;
            p96Var = y96Var2.m().b;
        }
    }

    @Override // lg6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // lg6
    public final boolean d(y96 y96Var) {
        return this.e == y96Var;
    }

    @Override // lg6
    public final boolean e() {
        return this.e.m().b.compareTo(p96.d) >= 0;
    }
}
