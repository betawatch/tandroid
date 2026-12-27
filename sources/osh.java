// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class osh extends loh {
    public final transient hjf h;
    public final transient Object[] n;
    public final transient boolean r;

    public osh(hjf hjfVar, Object[] objArr) {
        super((byte) 2);
        this.h = hjfVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // ykf
    public final int c(Object[] objArr) {
        yih yihVar = this.f;
        if (yihVar == null) {
            yihVar = new csh(this);
            this.f = yihVar;
        }
        return yihVar.c(objArr);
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
        yih yihVar = this.f;
        if (yihVar == null) {
            yihVar = new csh(this);
            this.f = yihVar;
        }
        return yihVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
