// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jje extends fie {
    public final transient vkd s;
    public final transient Object[] w;
    public final transient int x;

    public jje(vkd vkdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = vkdVar;
        this.w = objArr;
        this.x = i;
    }

    public final jhe A() {
        return new dje(this);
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
        jhe jheVar = this.n;
        if (jheVar == null) {
            jheVar = A();
            this.n = jheVar;
        }
        return jheVar.listIterator(0);
    }

    @Override // zcd
    public final int p(Object[] objArr) {
        jhe jheVar = this.n;
        if (jheVar == null) {
            jheVar = A();
            this.n = jheVar;
        }
        return jheVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
