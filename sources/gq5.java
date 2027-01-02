// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gq5 extends jq5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ hq5 e;

    public /* synthetic */ gq5(hq5 hq5Var, byte b) {
        this.d = b;
        this.e = hq5Var;
    }

    @Override // tp5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        hq5 hq5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof rt7) {
                    rt7 rt7Var = (rt7) obj;
                    if (rt7Var.a() > 0) {
                        if (((ja9) hq5Var).e.b(rt7Var.a) == rt7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ja9) hq5Var).contains(obj);
        }
    }

    @Override // tp5
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // jq5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // tp5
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
    public final ugf iterator() {
        return c().listIterator(0);
    }

    @Override // jq5
    public final xp5 r() {
        return new xq5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        hq5 hq5Var = this.e;
        switch (b) {
            case 0:
                return hq5Var.o().size();
            default:
                return ((ja9) hq5Var).e.c;
        }
    }
}
