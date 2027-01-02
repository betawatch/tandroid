// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ab6 extends bb6 implements o46 {
    public final r46 e;
    public final /* synthetic */ sk7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab6(sk7 sk7Var, r46 r46Var, yt7 yt7Var) {
        super(sk7Var, yt7Var);
        this.f = sk7Var;
        this.e = r46Var;
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        r46 r46Var2 = this.e;
        i46 i46Var = r46Var2.m().b;
        if (i46Var == i46.a) {
            this.f.h(this.a);
            return;
        }
        i46 i46Var2 = null;
        while (i46Var2 != i46Var) {
            a(e());
            i46Var2 = i46Var;
            i46Var = r46Var2.m().b;
        }
    }

    @Override // bb6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // bb6
    public final boolean d(r46 r46Var) {
        return this.e == r46Var;
    }

    @Override // bb6
    public final boolean e() {
        return this.e.m().b.compareTo(i46.d) >= 0;
    }
}
