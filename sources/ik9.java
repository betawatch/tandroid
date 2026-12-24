// default package

import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ik9 extends xv5 {
    public final transient pv5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ik9(pv5 pv5Var, Object[] objArr, int i, int i2) {
        this.d = pv5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // fv5, java.util.AbstractCollection, java.util.Collection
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

    @Override // fv5
    public final int i(int i, Object[] objArr) {
        return c().i(i, objArr);
    }

    @Override // fv5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final xmc iterator() {
        return c().listIterator(0);
    }

    @Override // xv5
    public final lv5 r() {
        return new hk9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
