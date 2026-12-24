// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k16 extends n16 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ l16 e;

    public /* synthetic */ k16(l16 l16Var, byte b) {
        this.d = b;
        this.e = l16Var;
    }

    @Override // w06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        l16 l16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof u68) {
                    u68 u68Var = (u68) obj;
                    if (u68Var.a() > 0) {
                        if (((fr9) l16Var).e.b(u68Var.a) == u68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((fr9) l16Var).contains(obj);
        }
    }

    @Override // w06
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // n16, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // w06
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
    public final fvc iterator() {
        return c().listIterator(0);
    }

    @Override // n16
    public final b16 r() {
        return new b26(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        l16 l16Var = this.e;
        switch (b) {
            case 0:
                return l16Var.o().size();
            default:
                return ((fr9) l16Var).e.c;
        }
    }
}
