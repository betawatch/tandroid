// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ag9 extends dt5 {
    public final transient vs5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ag9(vs5 vs5Var, Object[] objArr, int i, int i2) {
        this.d = vs5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // ls5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // ls5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ls5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final khc iterator() {
        return h().listIterator(0);
    }

    @Override // dt5
    public final rs5 r() {
        return new zf9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
