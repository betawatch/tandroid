// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tb9 extends aq5 {
    public final transient sp5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public tb9(sp5 sp5Var, Object[] objArr, int i, int i2) {
        this.d = sp5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // ip5, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // ip5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ip5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final mcc iterator() {
        return h().listIterator(0);
    }

    @Override // aq5
    public final op5 r() {
        return new sb9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
