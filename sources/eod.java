// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eod extends knd {
    public final transient ymd r;
    public final transient Object[] s;
    public final transient int w;

    public eod(ymd ymdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = ymdVar;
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
        kmd kmdVar = this.n;
        if (kmdVar == null) {
            kmdVar = new aod(this);
            this.n = kmdVar;
        }
        return kmdVar.listIterator(0);
    }

    @Override // afd
    public final int p(Object[] objArr) {
        kmd kmdVar = this.n;
        if (kmdVar == null) {
            kmdVar = new aod(this);
            this.n = kmdVar;
        }
        return kmdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
