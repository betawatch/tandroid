// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lu5 extends ou5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ mu5 e;

    public /* synthetic */ lu5(mu5 mu5Var, byte b) {
        this.d = b;
        this.e = mu5Var;
    }

    @Override // wt5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        mu5 mu5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof oy7) {
                    oy7 oy7Var = (oy7) obj;
                    if (oy7Var.a() > 0) {
                        if (((sh9) mu5Var).e.b(oy7Var.a) == oy7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((sh9) mu5Var).contains(obj);
        }
    }

    @Override // ou5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // wt5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // wt5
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
    public final lic iterator() {
        return h().listIterator(0);
    }

    @Override // ou5
    public final cu5 r() {
        return new av5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        mu5 mu5Var = this.e;
        switch (b) {
            case 0:
                sh9 sh9Var = (sh9) mu5Var;
                lu5 lu5Var = sh9Var.h;
                if (lu5Var == null) {
                    lu5Var = new lu5(sh9Var, (byte) 1);
                    sh9Var.h = lu5Var;
                }
                return lu5Var.size();
            default:
                return ((sh9) mu5Var).e.c;
        }
    }
}
