// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ss5 extends vs5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ts5 e;

    public /* synthetic */ ss5(ts5 ts5Var, byte b) {
        this.d = b;
        this.e = ts5Var;
    }

    @Override // ds5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        ts5 ts5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof tv7) {
                    tv7 tv7Var = (tv7) obj;
                    if (tv7Var.a() > 0) {
                        if (((ze9) ts5Var).e.b(tv7Var.a) == tv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ze9) ts5Var).contains(obj);
        }
    }

    @Override // vs5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // ds5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ds5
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

    @Override // vs5
    public final js5 r() {
        return new ht5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        ts5 ts5Var = this.e;
        switch (b) {
            case 0:
                ze9 ze9Var = (ze9) ts5Var;
                ss5 ss5Var = ze9Var.h;
                if (ss5Var == null) {
                    ss5Var = new ss5(ze9Var, (byte) 1);
                    ze9Var.h = ss5Var;
                }
                return ss5Var.size();
            default:
                return ((ze9) ts5Var).e.c;
        }
    }
}
