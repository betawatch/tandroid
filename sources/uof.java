// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uof extends skf {
    public final transient hfd h;
    public final transient Object[] n;
    public final transient boolean r;

    public uof(hfd hfdVar, Object[] objArr) {
        super((byte) 2);
        this.h = hfdVar;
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

    @Override // zgd
    public final int h(Object[] objArr) {
        fff fffVar = this.f;
        if (fffVar == null) {
            fffVar = new iof(this);
            this.f = fffVar;
        }
        return fffVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        fff fffVar = this.f;
        if (fffVar == null) {
            fffVar = new iof(this);
            this.f = fffVar;
        }
        return fffVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
