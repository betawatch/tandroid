// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nod extends hld {
    public final transient rhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public nod(rhd rhdVar, Object[] objArr) {
        super((byte) 0);
        this.h = rhdVar;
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

    @Override // jjd
    public final int h(Object[] objArr) {
        mkd mkdVar = this.f;
        if (mkdVar == null) {
            mkdVar = new iod(this);
            this.f = mkdVar;
        }
        return mkdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        mkd mkdVar = this.f;
        if (mkdVar == null) {
            mkdVar = new iod(this);
            this.f = mkdVar;
        }
        return mkdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
