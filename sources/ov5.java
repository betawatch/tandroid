// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ov5 extends rv5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ pv5 e;

    public /* synthetic */ ov5(pv5 pv5Var, byte b) {
        this.d = b;
        this.e = pv5Var;
    }

    @Override // av5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        pv5 pv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof o08) {
                    o08 o08Var = (o08) obj;
                    if (o08Var.a() > 0) {
                        if (((mj9) pv5Var).e.b(o08Var.a) == o08Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((mj9) pv5Var).contains(obj);
        }
    }

    @Override // av5
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // rv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // av5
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
    public final s8f iterator() {
        return c().listIterator(0);
    }

    @Override // rv5
    public final fv5 r() {
        return new fw5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        pv5 pv5Var = this.e;
        switch (b) {
            case 0:
                return pv5Var.o().size();
            default:
                return ((mj9) pv5Var).e.c;
        }
    }
}
