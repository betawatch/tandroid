// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d06 extends g06 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ e06 e;

    public /* synthetic */ d06(e06 e06Var, byte b) {
        this.d = b;
        this.e = e06Var;
    }

    @Override // pz5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        e06 e06Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof f58) {
                    f58 f58Var = (f58) obj;
                    if (f58Var.a() > 0) {
                        if (((np9) e06Var).e.b(f58Var.a) == f58Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((np9) e06Var).contains(obj);
        }
    }

    @Override // pz5
    public final int g(int i, Object[] objArr) {
        return f().g(i, objArr);
    }

    @Override // g06, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // pz5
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
    public final xsc iterator() {
        return f().listIterator(0);
    }

    @Override // g06
    public final uz5 r() {
        return new u06(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        e06 e06Var = this.e;
        switch (b) {
            case 0:
                return e06Var.o().size();
            default:
                return ((np9) e06Var).e.c;
        }
    }
}
