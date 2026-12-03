// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ts5 extends ws5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ us5 e;

    public /* synthetic */ ts5(us5 us5Var, byte b) {
        this.d = b;
        this.e = us5Var;
    }

    @Override // es5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        us5 us5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof tv7) {
                    tv7 tv7Var = (tv7) obj;
                    if (tv7Var.a() > 0) {
                        if (((ze9) us5Var).e.b(tv7Var.a) == tv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ze9) us5Var).contains(obj);
        }
    }

    @Override // ws5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // es5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // es5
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
    public final vfc iterator() {
        return h().listIterator(0);
    }

    @Override // ws5
    public final ks5 r() {
        return new it5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        us5 us5Var = this.e;
        switch (b) {
            case 0:
                ze9 ze9Var = (ze9) us5Var;
                ts5 ts5Var = ze9Var.h;
                if (ts5Var == null) {
                    ts5Var = new ts5(ze9Var, (byte) 1);
                    ze9Var.h = ts5Var;
                }
                return ts5Var.size();
            default:
                return ((ze9) us5Var).e.c;
        }
    }
}
