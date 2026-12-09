// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mf6 extends nf6 implements y86 {
    public final b96 e;
    public final /* synthetic */ qp7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf6(qp7 qp7Var, b96 b96Var, vy7 vy7Var) {
        super(qp7Var, vy7Var);
        this.f = qp7Var;
        this.e = b96Var;
    }

    @Override // y86
    public final void b(b96 b96Var, r86 r86Var) {
        b96 b96Var2 = this.e;
        s86 s86Var = b96Var2.m().b;
        if (s86Var == s86.a) {
            this.f.h(this.a);
            return;
        }
        s86 s86Var2 = null;
        while (s86Var2 != s86Var) {
            a(e());
            s86Var2 = s86Var;
            s86Var = b96Var2.m().b;
        }
    }

    @Override // nf6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // nf6
    public final boolean d(b96 b96Var) {
        return this.e == b96Var;
    }

    @Override // nf6
    public final boolean e() {
        return this.e.m().b.compareTo(s86.d) >= 0;
    }
}
