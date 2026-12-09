// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qje extends mie {
    public final transient dld s;
    public final transient Object[] w;
    public final transient int x;

    public qje(dld dldVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = dldVar;
        this.w = objArr;
        this.x = i;
    }

    public final qhe A() {
        return new kje(this);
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
        qhe qheVar = this.n;
        if (qheVar == null) {
            qheVar = A();
            this.n = qheVar;
        }
        return qheVar.listIterator(0);
    }

    @Override // gdd
    public final int p(Object[] objArr) {
        qhe qheVar = this.n;
        if (qheVar == null) {
            qheVar = A();
            this.n = qheVar;
        }
        return qheVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
