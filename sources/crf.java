// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class crf extends anf {
    public final transient qhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public crf(qhd qhdVar, Object[] objArr) {
        super((byte) 2);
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
        nhf nhfVar = this.f;
        if (nhfVar == null) {
            nhfVar = new qqf(this);
            this.f = nhfVar;
        }
        return nhfVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nhf nhfVar = this.f;
        if (nhfVar == null) {
            nhfVar = new qqf(this);
            this.f = nhfVar;
        }
        return nhfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
