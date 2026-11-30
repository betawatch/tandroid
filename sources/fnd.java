// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fnd extends qkd {
    public final transient ved h;
    public final transient Object[] n;
    public final transient boolean r;

    public fnd(ved vedVar, Object[] objArr) {
        super((byte) 1);
        this.h = vedVar;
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

    @Override // ngd
    public final int h(Object[] objArr) {
        dkd dkdVar = this.f;
        if (dkdVar == null) {
            dkdVar = new and(this);
            this.f = dkdVar;
        }
        return dkdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        dkd dkdVar = this.f;
        if (dkdVar == null) {
            dkdVar = new and(this);
            this.f = dkdVar;
        }
        return dkdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
