// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k5e extends g2e {
    public final transient ryd h;
    public final transient Object[] n;
    public final transient boolean r;

    public k5e(ryd rydVar, Object[] objArr) {
        super((byte) 0);
        this.h = rydVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // i0e
    public final int c(Object[] objArr) {
        l1e l1eVar = this.f;
        if (l1eVar == null) {
            l1eVar = new f5e(this);
            this.f = l1eVar;
        }
        return l1eVar.c(objArr);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        l1e l1eVar = this.f;
        if (l1eVar == null) {
            l1eVar = new f5e(this);
            this.f = l1eVar;
        }
        return l1eVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
