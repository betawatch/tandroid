// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c16 extends f16 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ d16 e;

    public /* synthetic */ c16(d16 d16Var, byte b) {
        this.d = b;
        this.e = d16Var;
    }

    @Override // o06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        d16 d16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof p68) {
                    p68 p68Var = (p68) obj;
                    if (p68Var.a() > 0) {
                        if (((zq9) d16Var).e.b(p68Var.a) == p68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((zq9) d16Var).contains(obj);
        }
    }

    @Override // o06
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // f16, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // o06
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final jee iterator() {
        return c().listIterator(0);
    }

    @Override // f16
    public final t06 r() {
        return new t16(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        d16 d16Var = this.e;
        switch (b) {
            case 0:
                return d16Var.o().size();
            default:
                return ((zq9) d16Var).e.c;
        }
    }
}
