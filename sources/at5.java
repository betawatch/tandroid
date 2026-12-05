// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class at5 extends dt5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ bt5 e;

    public /* synthetic */ at5(bt5 bt5Var, byte b) {
        this.d = b;
        this.e = bt5Var;
    }

    @Override // ls5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        bt5 bt5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof cx7) {
                    cx7 cx7Var = (cx7) obj;
                    if (cx7Var.a() > 0) {
                        if (((eg9) bt5Var).e.b(cx7Var.a) == cx7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((eg9) bt5Var).contains(obj);
        }
    }

    @Override // dt5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // ls5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ls5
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
    public final khc iterator() {
        return h().listIterator(0);
    }

    @Override // dt5
    public final rs5 r() {
        return new pt5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        bt5 bt5Var = this.e;
        switch (b) {
            case 0:
                eg9 eg9Var = (eg9) bt5Var;
                at5 at5Var = eg9Var.h;
                if (at5Var == null) {
                    at5Var = new at5(eg9Var, (byte) 1);
                    eg9Var.h = at5Var;
                }
                return at5Var.size();
            default:
                return ((eg9) bt5Var).e.c;
        }
    }
}
