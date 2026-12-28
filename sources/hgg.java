// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hgg extends edg {
    public final transient o9g h;
    public final transient Object[] n;
    public final transient boolean r;

    public hgg(o9g o9gVar, Object[] objArr) {
        super((byte) 0);
        this.h = o9gVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // gbg
    public final int c(Object[] objArr) {
        jcg jcgVar = this.f;
        if (jcgVar == null) {
            jcgVar = new cgg(this);
            this.f = jcgVar;
        }
        return jcgVar.c(objArr);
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
        jcg jcgVar = this.f;
        if (jcgVar == null) {
            jcgVar = new cgg(this);
            this.f = jcgVar;
        }
        return jcgVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
