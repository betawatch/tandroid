// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class iuf extends gqf {
    public final transient vkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public iuf(vkd vkdVar, Object[] objArr) {
        super((byte) 2);
        this.h = vkdVar;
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

    @Override // pmd
    public final int h(Object[] objArr) {
        tkf tkfVar = this.f;
        if (tkfVar == null) {
            tkfVar = new wtf(this);
            this.f = tkfVar;
        }
        return tkfVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        tkf tkfVar = this.f;
        if (tkfVar == null) {
            tkfVar = new wtf(this);
            this.f = tkfVar;
        }
        return tkfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
