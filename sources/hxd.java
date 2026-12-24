// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hxd extends bud {
    public final transient kqd h;
    public final transient Object[] n;
    public final transient boolean r;

    public hxd(kqd kqdVar, Object[] objArr) {
        super((byte) 0);
        this.h = kqdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // dsd
    public final int c(Object[] objArr) {
        gtd gtdVar = this.f;
        if (gtdVar == null) {
            gtdVar = new cxd(this);
            this.f = gtdVar;
        }
        return gtdVar.c(objArr);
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
        gtd gtdVar = this.f;
        if (gtdVar == null) {
            gtdVar = new cxd(this);
            this.f = gtdVar;
        }
        return gtdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
