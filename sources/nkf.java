// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nkf extends tjf {
    public final transient hjf r;
    public final transient Object[] s;
    public final transient int w;

    public nkf(hjf hjfVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = hjfVar;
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
        tif tifVar = this.n;
        if (tifVar == null) {
            tifVar = new jkf(this);
            this.n = tifVar;
        }
        return tifVar.listIterator(0);
    }

    @Override // kbf
    public final int p(Object[] objArr) {
        tif tifVar = this.n;
        if (tifVar == null) {
            tifVar = new jkf(this);
            this.n = tifVar;
        }
        return tifVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
