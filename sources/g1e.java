// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g1e extends m0e {
    public final transient a0e r;
    public final transient Object[] s;
    public final transient int w;

    public g1e(a0e a0eVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = a0eVar;
        this.s = objArr;
        this.w = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        mzd mzdVar = this.n;
        if (mzdVar == null) {
            mzdVar = new c1e(this);
            this.n = mzdVar;
        }
        return mzdVar.listIterator(0);
    }

    @Override // esd
    public final int p(Object[] objArr) {
        mzd mzdVar = this.n;
        if (mzdVar == null) {
            mzdVar = new c1e(this);
            this.n = mzdVar;
        }
        return mzdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
