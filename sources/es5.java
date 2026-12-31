// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class es5 extends hs5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ fs5 e;

    public /* synthetic */ es5(fs5 fs5Var, byte b) {
        this.d = b;
        this.e = fs5Var;
    }

    @Override // rr5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        fs5 fs5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof hw7) {
                    hw7 hw7Var = (hw7) obj;
                    if (hw7Var.a() > 0) {
                        if (((ce9) fs5Var).e.b(hw7Var.a) == hw7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ce9) fs5Var).contains(obj);
        }
    }

    @Override // rr5
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // hs5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // rr5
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
    public final vgf iterator() {
        return c().listIterator(0);
    }

    @Override // hs5
    public final vr5 r() {
        return new vs5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        fs5 fs5Var = this.e;
        switch (b) {
            case 0:
                return fs5Var.o().size();
            default:
                return ((ce9) fs5Var).e.c;
        }
    }
}
