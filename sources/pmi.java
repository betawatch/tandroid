// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pmi extends nii {
    public final transient idg h;
    public final transient Object[] n;
    public final transient boolean r;

    public pmi(idg idgVar, Object[] objArr) {
        super((byte) 2);
        this.h = idgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // afg
    public final int c(Object[] objArr) {
        zci zciVar = this.f;
        if (zciVar == null) {
            zciVar = new dmi(this);
            this.f = zciVar;
        }
        return zciVar.c(objArr);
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
        zci zciVar = this.f;
        if (zciVar == null) {
            zciVar = new dmi(this);
            this.f = zciVar;
        }
        return zciVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
