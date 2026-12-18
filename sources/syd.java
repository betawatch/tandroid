// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class syd extends yxd {
    public final transient mxd r;
    public final transient Object[] s;
    public final transient int w;

    public syd(mxd mxdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = mxdVar;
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
        ywd ywdVar = this.n;
        if (ywdVar == null) {
            ywdVar = new oyd(this);
            this.n = ywdVar;
        }
        return ywdVar.listIterator(0);
    }

    @Override // qpd
    public final int p(Object[] objArr) {
        ywd ywdVar = this.n;
        if (ywdVar == null) {
            ywdVar = new oyd(this);
            this.n = ywdVar;
        }
        return ywdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
