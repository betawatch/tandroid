// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qsd extends cqd {
    public final transient ekd h;
    public final transient Object[] n;
    public final transient boolean r;

    public qsd(ekd ekdVar, Object[] objArr) {
        super((byte) 1);
        this.h = ekdVar;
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

    @Override // yld
    public final int h(Object[] objArr) {
        opd opdVar = this.f;
        if (opdVar == null) {
            opdVar = new msd(this);
            this.f = opdVar;
        }
        return opdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        opd opdVar = this.f;
        if (opdVar == null) {
            opdVar = new msd(this);
            this.f = opdVar;
        }
        return opdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
