// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ard extends mod {
    public final transient pid h;
    public final transient Object[] n;
    public final transient boolean r;

    public ard(pid pidVar, Object[] objArr) {
        super((byte) 1);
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
        ynd yndVar = this.f;
        if (yndVar == null) {
            yndVar = new wqd(this);
            this.f = yndVar;
        }
        return yndVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ynd yndVar = this.f;
        if (yndVar == null) {
            yndVar = new wqd(this);
            this.f = yndVar;
        }
        return yndVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
