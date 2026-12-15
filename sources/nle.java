// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nle extends jke {
    public final transient and s;
    public final transient Object[] w;
    public final transient int x;

    public nle(and andVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = andVar;
        this.w = objArr;
        this.x = i;
    }

    public final nje A() {
        return new hle(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nje njeVar = this.n;
        if (njeVar == null) {
            njeVar = A();
            this.n = njeVar;
        }
        return njeVar.listIterator(0);
    }

    @Override // cfd
    public final int p(Object[] objArr) {
        nje njeVar = this.n;
        if (njeVar == null) {
            njeVar = A();
            this.n = njeVar;
        }
        return njeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
