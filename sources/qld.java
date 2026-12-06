// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qld extends wkd {
    public final transient kkd r;
    public final transient Object[] s;
    public final transient int w;

    public qld(kkd kkdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = kkdVar;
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
        wjd wjdVar = this.n;
        if (wjdVar == null) {
            wjdVar = new mld(this);
            this.n = wjdVar;
        }
        return wjdVar.listIterator(0);
    }

    @Override // ncd
    public final int p(Object[] objArr) {
        wjd wjdVar = this.n;
        if (wjdVar == null) {
            wjdVar = new mld(this);
            this.n = wjdVar;
        }
        return wjdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
