// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class br5 extends er5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ cr5 e;

    public /* synthetic */ br5(cr5 cr5Var, byte b) {
        this.d = b;
        this.e = cr5Var;
    }

    @Override // mq5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        cr5 cr5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof yt7) {
                    yt7 yt7Var = (yt7) obj;
                    if (yt7Var.a() > 0) {
                        if (((ed9) cr5Var).e.b(yt7Var.a) == yt7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ed9) cr5Var).contains(obj);
        }
    }

    @Override // er5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // mq5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // mq5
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
    public final tdc iterator() {
        return h().listIterator(0);
    }

    @Override // er5
    public final sq5 r() {
        return new qr5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        cr5 cr5Var = this.e;
        switch (b) {
            case 0:
                ed9 ed9Var = (ed9) cr5Var;
                br5 br5Var = ed9Var.h;
                if (br5Var == null) {
                    br5Var = new br5(ed9Var, (byte) 1);
                    ed9Var.h = br5Var;
                }
                return br5Var.size();
            default:
                return ((ed9) cr5Var).e.c;
        }
    }
}
