// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sie extends ohe {
    public final transient ekd s;
    public final transient Object[] w;
    public final transient int x;

    public sie(ekd ekdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = ekdVar;
        this.w = objArr;
        this.x = i;
    }

    public final sge A() {
        return new mie(this);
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
        sge sgeVar = this.n;
        if (sgeVar == null) {
            sgeVar = A();
            this.n = sgeVar;
        }
        return sgeVar.listIterator(0);
    }

    @Override // hcd
    public final int p(Object[] objArr) {
        sge sgeVar = this.n;
        if (sgeVar == null) {
            sgeVar = A();
            this.n = sgeVar;
        }
        return sgeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
