// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ble extends xje {
    public final transient pmd s;
    public final transient Object[] w;
    public final transient int x;

    public ble(pmd pmdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = pmdVar;
        this.w = objArr;
        this.x = i;
    }

    public final bje A() {
        return new vke(this);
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
        bje bjeVar = this.n;
        if (bjeVar == null) {
            bjeVar = A();
            this.n = bjeVar;
        }
        return bjeVar.listIterator(0);
    }

    @Override // red
    public final int p(Object[] objArr) {
        bje bjeVar = this.n;
        if (bjeVar == null) {
            bjeVar = A();
            this.n = bjeVar;
        }
        return bjeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
