// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tti extends rpi {
    public final transient rkg h;
    public final transient Object[] n;
    public final transient boolean r;

    public tti(rkg rkgVar, Object[] objArr) {
        super((byte) 2);
        this.h = rkgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // kmg
    public final int c(Object[] objArr) {
        gki gkiVar = this.f;
        if (gkiVar == null) {
            gkiVar = new hti(this);
            this.f = gkiVar;
        }
        return gkiVar.c(objArr);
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
        gki gkiVar = this.f;
        if (gkiVar == null) {
            gkiVar = new hti(this);
            this.f = gkiVar;
        }
        return gkiVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
