// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bgg extends xeg {
    public final transient shf s;
    public final transient Object[] w;
    public final transient int x;

    public bgg(shf shfVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = shfVar;
        this.w = objArr;
        this.x = i;
    }

    public final beg A() {
        return new vfg(this);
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
        beg begVar = this.n;
        if (begVar == null) {
            begVar = A();
            this.n = begVar;
        }
        return begVar.listIterator(0);
    }

    @Override // v9f
    public final int p(Object[] objArr) {
        beg begVar = this.n;
        if (begVar == null) {
            begVar = A();
            this.n = begVar;
        }
        return begVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
