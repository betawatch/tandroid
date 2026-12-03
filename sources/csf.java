// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class csf extends aof {
    public final transient pid h;
    public final transient Object[] n;
    public final transient boolean r;

    public csf(pid pidVar, Object[] objArr) {
        super((byte) 2);
        this.h = pidVar;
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

    @Override // ikd
    public final int h(Object[] objArr) {
        nif nifVar = this.f;
        if (nifVar == null) {
            nifVar = new qrf(this);
            this.f = nifVar;
        }
        return nifVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nif nifVar = this.f;
        if (nifVar == null) {
            nifVar = new qrf(this);
            this.f = nifVar;
        }
        return nifVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
