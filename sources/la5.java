// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class la5 implements ma5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ m9g b;

    public la5(boolean[] zArr, m9g m9gVar) {
        this.a = zArr;
        this.b = m9gVar;
    }

    @Override // ma5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // ma5
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        m9g m9gVar = this.b;
        m9gVar.b.b(4, null, m9gVar.c);
    }

    public final void d(pdd pddVar) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        m9g m9gVar = this.b;
        q9g.x(m9gVar.a, m9gVar.b, m9gVar.c, pddVar, m9gVar.d);
    }
}
