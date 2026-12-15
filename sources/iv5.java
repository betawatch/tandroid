// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class iv5 extends lv5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ jv5 e;

    public /* synthetic */ iv5(jv5 jv5Var, byte b) {
        this.d = b;
        this.e = jv5Var;
    }

    @Override // tu5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        jv5 jv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof cz7) {
                    cz7 cz7Var = (cz7) obj;
                    if (cz7Var.a() > 0) {
                        if (((pi9) jv5Var).e.b(cz7Var.a) == cz7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((pi9) jv5Var).contains(obj);
        }
    }

    @Override // lv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // tu5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // tu5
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
    public final dkc iterator() {
        return h().listIterator(0);
    }

    @Override // lv5
    public final zu5 r() {
        return new xv5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        jv5 jv5Var = this.e;
        switch (b) {
            case 0:
                pi9 pi9Var = (pi9) jv5Var;
                iv5 iv5Var = pi9Var.h;
                if (iv5Var == null) {
                    iv5Var = new iv5(pi9Var, (byte) 1);
                    pi9Var.h = iv5Var;
                }
                return iv5Var.size();
            default:
                return ((pi9) jv5Var).e.c;
        }
    }
}
