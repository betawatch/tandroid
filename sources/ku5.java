// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ku5 extends nu5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ lu5 e;

    public /* synthetic */ ku5(lu5 lu5Var, byte b) {
        this.d = b;
        this.e = lu5Var;
    }

    @Override // vt5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        byte b = this.d;
        lu5 lu5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof by7) {
                    by7 by7Var = (by7) obj;
                    if (by7Var.a() > 0) {
                        if (((jh9) lu5Var).e.b(by7Var.a) == by7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((jh9) lu5Var).contains(obj);
        }
    }

    @Override // nu5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // vt5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // vt5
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
    public final bic iterator() {
        return h().listIterator(0);
    }

    @Override // nu5
    public final bu5 r() {
        return new zu5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        lu5 lu5Var = this.e;
        switch (b) {
            case 0:
                jh9 jh9Var = (jh9) lu5Var;
                ku5 ku5Var = jh9Var.h;
                if (ku5Var == null) {
                    ku5Var = new ku5(jh9Var, (byte) 1);
                    jh9Var.h = ku5Var;
                }
                return ku5Var.size();
            default:
                return ((jh9) lu5Var).e.c;
        }
    }
}
