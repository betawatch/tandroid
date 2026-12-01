// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class aqd extends mnd {
    public final transient qhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public aqd(qhd qhdVar, Object[] objArr) {
        super((byte) 1);
        this.h = qhdVar;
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

    @Override // ijd
    public final int h(Object[] objArr) {
        ymd ymdVar = this.f;
        if (ymdVar == null) {
            ymdVar = new wpd(this);
            this.f = ymdVar;
        }
        return ymdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ymd ymdVar = this.f;
        if (ymdVar == null) {
            ymdVar = new wpd(this);
            this.f = ymdVar;
        }
        return ymdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
