// default package

import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class fe9 extends as5 {
    public final transient sr5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public fe9(sr5 sr5Var, Object[] objArr, int i, int i2) {
        this.d = sr5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // ir5, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // ir5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ir5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final afc iterator() {
        return h().listIterator(0);
    }

    @Override // as5
    public final or5 r() {
        return new ee9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
