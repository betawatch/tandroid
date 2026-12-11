// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fh9 extends nu5 {
    public final transient fu5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public fh9(fu5 fu5Var, Object[] objArr, int i, int i2) {
        this.d = fu5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // vt5, java.util.AbstractCollection, java.util.Collection, java.util.List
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

    @Override // vt5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // vt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final bic iterator() {
        return h().listIterator(0);
    }

    @Override // nu5
    public final bu5 r() {
        return new eh9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
