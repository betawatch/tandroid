// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class li9 extends lv5 {
    public final transient dv5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public li9(dv5 dv5Var, Object[] objArr, int i, int i2) {
        this.d = dv5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // tu5, java.util.AbstractCollection, java.util.Collection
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

    @Override // tu5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // tu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final dkc iterator() {
        return h().listIterator(0);
    }

    @Override // lv5
    public final zu5 r() {
        return new ki9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
