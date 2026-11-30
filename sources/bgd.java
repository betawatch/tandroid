// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bgd extends hfd {
    public final transient ved r;
    public final transient Object[] s;
    public final transient int w;

    public bgd(ved vedVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = vedVar;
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
        hed hedVar = this.n;
        if (hedVar == null) {
            hedVar = new xfd(this);
            this.n = hedVar;
        }
        return hedVar.listIterator(0);
    }

    @Override // y6d
    public final int p(Object[] objArr) {
        hed hedVar = this.n;
        if (hedVar == null) {
            hedVar = new xfd(this);
            this.n = hedVar;
        }
        return hedVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
