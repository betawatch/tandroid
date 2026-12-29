// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rlg extends ajg {
    public final transient idg h;
    public final transient Object[] n;
    public final transient boolean r;

    public rlg(idg idgVar, Object[] objArr) {
        super((byte) 1);
        this.h = idgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // afg
    public final int c(Object[] objArr) {
        nig nigVar = this.f;
        if (nigVar == null) {
            nigVar = new mlg(this);
            this.f = nigVar;
        }
        return nigVar.c(objArr);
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
        nig nigVar = this.f;
        if (nigVar == null) {
            nigVar = new mlg(this);
            this.f = nigVar;
        }
        return nigVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
