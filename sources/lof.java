// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lof extends hlf {
    public final transient shf h;
    public final transient Object[] n;
    public final transient boolean r;

    public lof(shf shfVar, Object[] objArr) {
        super((byte) 0);
        this.h = shfVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // jjf
    public final int c(Object[] objArr) {
        mkf mkfVar = this.f;
        if (mkfVar == null) {
            mkfVar = new gof(this);
            this.f = mkfVar;
        }
        return mkfVar.c(objArr);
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
        mkf mkfVar = this.f;
        if (mkfVar == null) {
            mkfVar = new gof(this);
            this.f = mkfVar;
        }
        return mkfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
