// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kv5 extends nv5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ lv5 e;

    public /* synthetic */ kv5(lv5 lv5Var, byte b) {
        this.d = b;
        this.e = lv5Var;
    }

    @Override // vu5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        byte b = this.d;
        lv5 lv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof ez7) {
                    ez7 ez7Var = (ez7) obj;
                    if (ez7Var.a() > 0) {
                        if (((ri9) lv5Var).e.b(ez7Var.a) == ez7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ri9) lv5Var).contains(obj);
        }
    }

    @Override // nv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // vu5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // vu5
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
    public final fkc iterator() {
        return h().listIterator(0);
    }

    @Override // nv5
    public final bv5 r() {
        return new zv5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        lv5 lv5Var = this.e;
        switch (b) {
            case 0:
                ri9 ri9Var = (ri9) lv5Var;
                kv5 kv5Var = ri9Var.h;
                if (kv5Var == null) {
                    kv5Var = new kv5(ri9Var, (byte) 1);
                    ri9Var.h = kv5Var;
                }
                return kv5Var.size();
            default:
                return ((ri9) lv5Var).e.c;
        }
    }
}
