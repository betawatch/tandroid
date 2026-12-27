// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aqf extends lnf {
    public final transient shf h;
    public final transient Object[] n;
    public final transient boolean r;

    public aqf(shf shfVar, Object[] objArr) {
        super((byte) 1);
        this.h = shfVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // jjf
    public final int c(Object[] objArr) {
        wmf wmfVar = this.f;
        if (wmfVar == null) {
            wmfVar = new vpf(this);
            this.f = wmfVar;
        }
        return wmfVar.c(objArr);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        wmf wmfVar = this.f;
        if (wmfVar == null) {
            wmfVar = new vpf(this);
            this.f = wmfVar;
        }
        return wmfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
