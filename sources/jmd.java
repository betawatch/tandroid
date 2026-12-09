// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jmd extends pld {
    public final transient dld r;
    public final transient Object[] s;
    public final transient int w;

    public jmd(dld dldVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = dldVar;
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
        pkd pkdVar = this.n;
        if (pkdVar == null) {
            pkdVar = new fmd(this);
            this.n = pkdVar;
        }
        return pkdVar.listIterator(0);
    }

    @Override // gdd
    public final int p(Object[] objArr) {
        pkd pkdVar = this.n;
        if (pkdVar == null) {
            pkdVar = new fmd(this);
            this.n = pkdVar;
        }
        return pkdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
