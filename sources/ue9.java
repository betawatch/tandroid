// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ue9 extends us5 {
    public final transient ms5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ue9(ms5 ms5Var, Object[] objArr, int i, int i2) {
        this.d = ms5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // cs5, java.util.AbstractCollection, java.util.Collection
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

    @Override // cs5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // cs5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final ufc iterator() {
        return h().listIterator(0);
    }

    @Override // us5
    public final is5 r() {
        return new te9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
