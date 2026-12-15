// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hv5 extends kv5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ iv5 e;

    public /* synthetic */ hv5(iv5 iv5Var, byte b) {
        this.d = b;
        this.e = iv5Var;
    }

    @Override // su5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        iv5 iv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof bz7) {
                    bz7 bz7Var = (bz7) obj;
                    if (bz7Var.a() > 0) {
                        if (((oi9) iv5Var).e.b(bz7Var.a) == bz7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((oi9) iv5Var).contains(obj);
        }
    }

    @Override // kv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // su5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // su5
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final bkc iterator() {
        return h().listIterator(0);
    }

    @Override // kv5
    public final yu5 r() {
        return new wv5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        iv5 iv5Var = this.e;
        switch (b) {
            case 0:
                oi9 oi9Var = (oi9) iv5Var;
                hv5 hv5Var = oi9Var.h;
                if (hv5Var == null) {
                    hv5Var = new hv5(oi9Var, (byte) 1);
                    oi9Var.h = hv5Var;
                }
                return hv5Var.size();
            default:
                return ((oi9) iv5Var).e.c;
        }
    }
}
