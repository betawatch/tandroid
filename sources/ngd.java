// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ngd extends tfd {
    public final transient hfd r;
    public final transient Object[] s;
    public final transient int w;

    public ngd(hfd hfdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = hfdVar;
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
        ted tedVar = this.n;
        if (tedVar == null) {
            tedVar = new jgd(this);
            this.n = tedVar;
        }
        return tedVar.listIterator(0);
    }

    @Override // k7d
    public final int p(Object[] objArr) {
        ted tedVar = this.n;
        if (tedVar == null) {
            tedVar = new jgd(this);
            this.n = tedVar;
        }
        return tedVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
