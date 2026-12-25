// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g16 extends j16 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ h16 e;

    public /* synthetic */ g16(h16 h16Var, byte b) {
        this.d = b;
        this.e = h16Var;
    }

    @Override // s06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        h16 h16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof g68) {
                    g68 g68Var = (g68) obj;
                    if (g68Var.a() > 0) {
                        if (((fq9) h16Var).e.b(g68Var.a) == g68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((fq9) h16Var).contains(obj);
        }
    }

    @Override // s06
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // j16, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // s06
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
    public final wtc iterator() {
        return c().listIterator(0);
    }

    @Override // j16
    public final x06 r() {
        return new x16(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        h16 h16Var = this.e;
        switch (b) {
            case 0:
                return h16Var.o().size();
            default:
                return ((fq9) h16Var).e.c;
        }
    }
}
