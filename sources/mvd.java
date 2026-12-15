// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mvd extends ysd {
    public final transient cnd h;
    public final transient Object[] n;
    public final transient boolean r;

    public mvd(cnd cndVar, Object[] objArr) {
        super((byte) 1);
        this.h = cndVar;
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

    @Override // vod
    public final int h(Object[] objArr) {
        lsd lsdVar = this.f;
        if (lsdVar == null) {
            lsdVar = new ivd(this);
            this.f = lsdVar;
        }
        return lsdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        lsd lsdVar = this.f;
        if (lsdVar == null) {
            lsdVar = new ivd(this);
            this.f = lsdVar;
        }
        return lsdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
