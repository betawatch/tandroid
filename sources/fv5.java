// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fv5 extends iv5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ gv5 e;

    public /* synthetic */ fv5(gv5 gv5Var, byte b) {
        this.d = b;
        this.e = gv5Var;
    }

    @Override // qu5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.d;
        gv5 gv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof yy7) {
                    yy7 yy7Var = (yy7) obj;
                    if (yy7Var.a() > 0) {
                        if (((li9) gv5Var).e.b(yy7Var.a) == yy7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((li9) gv5Var).contains(obj);
        }
    }

    @Override // iv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // qu5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // qu5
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
    public final ujc iterator() {
        return h().listIterator(0);
    }

    @Override // iv5
    public final wu5 r() {
        return new uv5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        gv5 gv5Var = this.e;
        switch (b) {
            case 0:
                li9 li9Var = (li9) gv5Var;
                fv5 fv5Var = li9Var.h;
                if (fv5Var == null) {
                    fv5Var = new fv5(li9Var, (byte) 1);
                    li9Var.h = fv5Var;
                }
                return fv5Var.size();
            default:
                return ((li9) gv5Var).e.c;
        }
    }
}
