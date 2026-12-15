// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lle extends hke {
    public final transient ymd s;
    public final transient Object[] w;
    public final transient int x;

    public lle(ymd ymdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = ymdVar;
        this.w = objArr;
        this.x = i;
    }

    public final lje A() {
        return new fle(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        lje ljeVar = this.n;
        if (ljeVar == null) {
            ljeVar = A();
            this.n = ljeVar;
        }
        return ljeVar.listIterator(0);
    }

    @Override // afd
    public final int p(Object[] objArr) {
        lje ljeVar = this.n;
        if (ljeVar == null) {
            ljeVar = A();
            this.n = ljeVar;
        }
        return ljeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
