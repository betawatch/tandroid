// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kvd extends wsd {
    public final transient and h;
    public final transient Object[] n;
    public final transient boolean r;

    public kvd(and andVar, Object[] objArr) {
        super((byte) 1);
        this.h = andVar;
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

    @Override // tod
    public final int h(Object[] objArr) {
        jsd jsdVar = this.f;
        if (jsdVar == null) {
            jsdVar = new gvd(this);
            this.f = jsdVar;
        }
        return jsdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        jsd jsdVar = this.f;
        if (jsdVar == null) {
            jsdVar = new gvd(this);
            this.f = jsdVar;
        }
        return jsdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
