// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ivd extends usd {
    public final transient ymd h;
    public final transient Object[] n;
    public final transient boolean r;

    public ivd(ymd ymdVar, Object[] objArr) {
        super((byte) 1);
        this.h = ymdVar;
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

    @Override // rod
    public final int h(Object[] objArr) {
        hsd hsdVar = this.f;
        if (hsdVar == null) {
            hsdVar = new evd(this);
            this.f = hsdVar;
        }
        return hsdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        hsd hsdVar = this.f;
        if (hsdVar == null) {
            hsdVar = new evd(this);
            this.f = hsdVar;
        }
        return hsdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
