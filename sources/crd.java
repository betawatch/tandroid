// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class crd extends wnd {
    public final transient ekd h;
    public final transient Object[] n;
    public final transient boolean r;

    public crd(ekd ekdVar, Object[] objArr) {
        super((byte) 0);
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
        bnd bndVar = this.f;
        if (bndVar == null) {
            bndVar = new xqd(this);
            this.f = bndVar;
        }
        return bndVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        bnd bndVar = this.f;
        if (bndVar == null) {
            bndVar = new xqd(this);
            this.f = bndVar;
        }
        return bndVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
