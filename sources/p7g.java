// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p7g implements w7g {
    public final m4g a;
    public final g8g b;

    public p7g(g8g g8gVar, r5g r5gVar, m4g m4gVar) {
        this.b = g8gVar;
        this.a = m4gVar;
    }

    @Override // w7g
    public final void a(Object obj) {
        this.b.getClass();
        f8g f8gVar = ((y5g) obj).zzc;
        if (f8gVar.d) {
            f8gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // w7g
    public final boolean b(y5g y5gVar, y5g y5gVar2) {
        this.b.getClass();
        return y5gVar.zzc.equals(y5gVar2.zzc);
    }

    @Override // w7g
    public final void c(Object obj, Object obj2) {
        x7g.o(this.b, obj, obj2);
    }

    @Override // w7g
    public final int d(y5g y5gVar) {
        this.b.getClass();
        f8g f8gVar = y5gVar.zzc;
        int i = f8gVar.c;
        if (i != -1) {
            return i;
        }
        f8gVar.c = 0;
        return 0;
    }

    @Override // w7g
    public final int e(y5g y5gVar) {
        this.b.getClass();
        y5gVar.zzc.getClass();
        return 506991;
    }

    @Override // w7g
    public final boolean f(Object obj) {
        yw2.u(obj);
        throw null;
    }

    @Override // w7g
    public final void g(Object obj, mkd mkdVar) {
        yw2.u(obj);
        throw null;
    }

    @Override // w7g
    public final y5g zzc() {
        m4g m4gVar = this.a;
        return m4gVar instanceof y5g ? (y5g) ((y5g) m4gVar).h(4, null) : ((x5g) ((y5g) m4gVar).h(5, null)).b();
    }
}
