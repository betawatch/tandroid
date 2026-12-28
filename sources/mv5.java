// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mv5 extends pv5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ nv5 e;

    public /* synthetic */ mv5(nv5 nv5Var, byte b) {
        this.d = b;
        this.e = nv5Var;
    }

    @Override // yu5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        byte b = this.d;
        nv5 nv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof iz7) {
                    iz7 iz7Var = (iz7) obj;
                    if (iz7Var.a() > 0) {
                        if (((uh9) nv5Var).e.b(iz7Var.a) == iz7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((uh9) nv5Var).contains(obj);
        }
    }

    @Override // yu5
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // pv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // yu5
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
    public final b5f iterator() {
        return c().listIterator(0);
    }

    @Override // pv5
    public final dv5 r() {
        return new dw5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        nv5 nv5Var = this.e;
        switch (b) {
            case 0:
                return nv5Var.o().size();
            default:
                return ((uh9) nv5Var).e.c;
        }
    }
}
