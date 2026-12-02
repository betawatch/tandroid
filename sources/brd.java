// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class brd extends nod {
    public final transient qid h;
    public final transient Object[] n;
    public final transient boolean r;

    public brd(qid qidVar, Object[] objArr) {
        super((byte) 1);
        this.h = qidVar;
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

    @Override // jkd
    public final int h(Object[] objArr) {
        znd zndVar = this.f;
        if (zndVar == null) {
            zndVar = new xqd(this);
            this.f = zndVar;
        }
        return zndVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        znd zndVar = this.f;
        if (zndVar == null) {
            zndVar = new xqd(this);
            this.f = zndVar;
        }
        return zndVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
