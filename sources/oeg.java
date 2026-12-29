// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oeg extends udg {
    public final transient idg r;
    public final transient Object[] s;
    public final transient int w;

    public oeg(idg idgVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = idgVar;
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
        ucg ucgVar = this.n;
        if (ucgVar == null) {
            ucgVar = new keg(this);
            this.n = ucgVar;
        }
        return ucgVar.listIterator(0);
    }

    @Override // o5g
    public final int p(Object[] objArr) {
        ucg ucgVar = this.n;
        if (ucgVar == null) {
            ucgVar = new keg(this);
            this.n = ucgVar;
        }
        return ucgVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
