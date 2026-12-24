// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qrd extends wqd {
    public final transient kqd r;
    public final transient Object[] s;
    public final transient int w;

    public qrd(kqd kqdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = kqdVar;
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
        wpd wpdVar = this.n;
        if (wpdVar == null) {
            wpdVar = new mrd(this);
            this.n = wpdVar;
        }
        return wpdVar.listIterator(0);
    }

    @Override // oid
    public final int p(Object[] objArr) {
        wpd wpdVar = this.n;
        if (wpdVar == null) {
            wpdVar = new mrd(this);
            this.n = wpdVar;
        }
        return wpdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
