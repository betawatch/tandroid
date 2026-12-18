// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jp9 extends g06 {
    public final transient yz5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public jp9(yz5 yz5Var, Object[] objArr, int i, int i2) {
        this.d = yz5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // pz5, java.util.AbstractCollection, java.util.Collection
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

    @Override // pz5
    public final int g(int i, Object[] objArr) {
        return f().g(i, objArr);
    }

    @Override // pz5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final xsc iterator() {
        return f().listIterator(0);
    }

    @Override // g06
    public final uz5 r() {
        return new ip9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
