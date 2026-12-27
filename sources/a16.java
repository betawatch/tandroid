// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a16 extends d16 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ b16 e;

    public /* synthetic */ a16(b16 b16Var, byte b) {
        this.d = b;
        this.e = b16Var;
    }

    @Override // m06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        b16 b16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof b68) {
                    b68 b68Var = (b68) obj;
                    if (b68Var.a() > 0) {
                        if (((aq9) b16Var).e.b(b68Var.a) == b68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((aq9) b16Var).contains(obj);
        }
    }

    @Override // m06
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // d16, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // m06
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
    public final xce iterator() {
        return c().listIterator(0);
    }

    @Override // d16
    public final r06 r() {
        return new r16(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        b16 b16Var = this.e;
        switch (b) {
            case 0:
                return b16Var.o().size();
            default:
                return ((aq9) b16Var).e.c;
        }
    }
}
