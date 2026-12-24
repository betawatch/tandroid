// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class br9 extends n16 {
    public final transient f16 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public br9(f16 f16Var, Object[] objArr, int i, int i2) {
        this.d = f16Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // w06, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // w06
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // w06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final fvc iterator() {
        return c().listIterator(0);
    }

    @Override // n16
    public final b16 r() {
        return new ar9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
