// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kg9 extends kt5 {
    public final transient ct5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public kg9(ct5 ct5Var, Object[] objArr, int i, int i2) {
        this.d = ct5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // ss5, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // ss5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ss5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final rhc iterator() {
        return h().listIterator(0);
    }

    @Override // kt5
    public final ys5 r() {
        return new jg9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
