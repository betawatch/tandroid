// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ege extends afe {
    public final transient rhd s;
    public final transient Object[] w;
    public final transient int x;

    public ege(rhd rhdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = rhdVar;
        this.w = objArr;
        this.x = i;
    }

    public final eee A() {
        return new yfe(this);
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
        eee eeeVar = this.n;
        if (eeeVar == null) {
            eeeVar = A();
            this.n = eeeVar;
        }
        return eeeVar.listIterator(0);
    }

    @Override // u9d
    public final int p(Object[] objArr) {
        eee eeeVar = this.n;
        if (eeeVar == null) {
            eeeVar = A();
            this.n = eeeVar;
        }
        return eeeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
