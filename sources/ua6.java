// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ua6 extends va6 implements h46 {
    public final k46 e;
    public final /* synthetic */ al7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua6(al7 al7Var, k46 k46Var, xs7 xs7Var) {
        super(al7Var, xs7Var);
        this.f = al7Var;
        this.e = k46Var;
    }

    @Override // h46
    public final void b(k46 k46Var, a46 a46Var) {
        k46 k46Var2 = this.e;
        b46 b46Var = k46Var2.m().b;
        if (b46Var == b46.a) {
            this.f.h(this.a);
            return;
        }
        b46 b46Var2 = null;
        while (b46Var2 != b46Var) {
            a(e());
            b46Var2 = b46Var;
            b46Var = k46Var2.m().b;
        }
    }

    @Override // va6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // va6
    public final boolean d(k46 k46Var) {
        return this.e == k46Var;
    }

    @Override // va6
    public final boolean e() {
        return this.e.m().b.compareTo(b46.d) >= 0;
    }
}
