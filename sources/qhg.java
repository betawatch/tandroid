// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qhg extends mgg {
    public final transient hjf s;
    public final transient Object[] w;
    public final transient int x;

    public qhg(hjf hjfVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = hjfVar;
        this.w = objArr;
        this.x = i;
    }

    public final qfg A() {
        return new khg(this);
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
        qfg qfgVar = this.n;
        if (qfgVar == null) {
            qfgVar = A();
            this.n = qfgVar;
        }
        return qfgVar.listIterator(0);
    }

    @Override // kbf
    public final int p(Object[] objArr) {
        qfg qfgVar = this.n;
        if (qfgVar == null) {
            qfgVar = A();
            this.n = qfgVar;
        }
        return qfgVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
