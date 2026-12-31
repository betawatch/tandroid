// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aui extends ypi {
    public final transient xkg h;
    public final transient Object[] n;
    public final transient boolean r;

    public aui(xkg xkgVar, Object[] objArr) {
        super((byte) 2);
        this.h = xkgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // pmg
    public final int c(Object[] objArr) {
        mki mkiVar = this.f;
        if (mkiVar == null) {
            mkiVar = new oti(this);
            this.f = mkiVar;
        }
        return mkiVar.c(objArr);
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
        mki mkiVar = this.f;
        if (mkiVar == null) {
            mkiVar = new oti(this);
            this.f = mkiVar;
        }
        return mkiVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
