// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rs5 extends us5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ss5 e;

    public /* synthetic */ rs5(ss5 ss5Var, byte b) {
        this.d = b;
        this.e = ss5Var;
    }

    @Override // cs5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        ss5 ss5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof sv7) {
                    sv7 sv7Var = (sv7) obj;
                    if (sv7Var.a() > 0) {
                        if (((ye9) ss5Var).e.b(sv7Var.a) == sv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ye9) ss5Var).contains(obj);
        }
    }

    @Override // us5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // cs5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // cs5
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
    public final ufc iterator() {
        return h().listIterator(0);
    }

    @Override // us5
    public final is5 r() {
        return new gt5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        ss5 ss5Var = this.e;
        switch (b) {
            case 0:
                ye9 ye9Var = (ye9) ss5Var;
                rs5 rs5Var = ye9Var.h;
                if (rs5Var == null) {
                    rs5Var = new rs5(ye9Var, (byte) 1);
                    ye9Var.h = rs5Var;
                }
                return rs5Var.size();
            default:
                return ((ye9) ss5Var).e.c;
        }
    }
}
