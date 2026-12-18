// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t5e extends e3e {
    public final transient mxd h;
    public final transient Object[] n;
    public final transient boolean r;

    public t5e(mxd mxdVar, Object[] objArr) {
        super((byte) 1);
        this.h = mxdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // dzd
    public final int f(Object[] objArr) {
        q2e q2eVar = this.f;
        if (q2eVar == null) {
            q2eVar = new o5e(this);
            this.f = q2eVar;
        }
        return q2eVar.f(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        q2e q2eVar = this.f;
        if (q2eVar == null) {
            q2eVar = new o5e(this);
            this.f = q2eVar;
        }
        return q2eVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
