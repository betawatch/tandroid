// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class in7 implements hb1, wtc {
    public final jb1 a;
    public final /* synthetic */ jn7 b;

    public in7(jn7 jn7Var, jb1 jb1Var) {
        this.b = jn7Var;
        this.a = jb1Var;
    }

    @Override // wtc
    public final void a(c4a c4aVar, int i) {
        this.a.a(c4aVar, i);
    }

    @Override // hb1
    public final yd3 b(Object obj, iu4 iu4Var) {
        jn7 jn7Var = this.b;
        ib1 ib1Var = new ib1(jn7Var, this);
        yd3 E = this.a.E((lec) obj, ib1Var);
        if (E != null) {
            jn7.h.set(jn7Var, null);
        }
        return E;
    }

    @Override // hb1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // dy2
    public final qy2 getContext() {
        return this.a.e;
    }

    @Override // dy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
