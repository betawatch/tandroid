// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cmd extends ild {
    public final transient vkd r;
    public final transient Object[] s;
    public final transient int w;

    public cmd(vkd vkdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = vkdVar;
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
        hkd hkdVar = this.n;
        if (hkdVar == null) {
            hkdVar = new yld(this);
            this.n = hkdVar;
        }
        return hkdVar.listIterator(0);
    }

    @Override // zcd
    public final int p(Object[] objArr) {
        hkd hkdVar = this.n;
        if (hkdVar == null) {
            hkdVar = new yld(this);
            this.n = hkdVar;
        }
        return hkdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
