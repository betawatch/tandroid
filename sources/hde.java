// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hde extends dce {
    public final transient ved s;
    public final transient Object[] w;
    public final transient int x;

    public hde(ved vedVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = vedVar;
        this.w = objArr;
        this.x = i;
    }

    public final hbe A() {
        return new bde(this);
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
        hbe hbeVar = this.n;
        if (hbeVar == null) {
            hbeVar = A();
            this.n = hbeVar;
        }
        return hbeVar.listIterator(0);
    }

    @Override // y6d
    public final int p(Object[] objArr) {
        hbe hbeVar = this.n;
        if (hbeVar == null) {
            hbeVar = A();
            this.n = hbeVar;
        }
        return hbeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
