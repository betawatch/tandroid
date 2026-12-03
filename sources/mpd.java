// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mpd extends gmd {
    public final transient pid h;
    public final transient Object[] n;
    public final transient boolean r;

    public mpd(pid pidVar, Object[] objArr) {
        super((byte) 0);
        this.h = pidVar;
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

    @Override // ikd
    public final int h(Object[] objArr) {
        lld lldVar = this.f;
        if (lldVar == null) {
            lldVar = new hpd(this);
            this.f = lldVar;
        }
        return lldVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        lld lldVar = this.f;
        if (lldVar == null) {
            lldVar = new hpd(this);
            this.f = lldVar;
        }
        return lldVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
