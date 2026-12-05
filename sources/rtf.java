// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rtf extends ppf {
    public final transient ekd h;
    public final transient Object[] n;
    public final transient boolean r;

    public rtf(ekd ekdVar, Object[] objArr) {
        super((byte) 2);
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
        ckf ckfVar = this.f;
        if (ckfVar == null) {
            ckfVar = new ftf(this);
            this.f = ckfVar;
        }
        return ckfVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ckf ckfVar = this.f;
        if (ckfVar == null) {
            ckfVar = new ftf(this);
            this.f = ckfVar;
        }
        return ckfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
