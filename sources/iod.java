// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iod extends ond {
    public final transient cnd r;
    public final transient Object[] s;
    public final transient int w;

    public iod(cnd cndVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = cndVar;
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
        omd omdVar = this.n;
        if (omdVar == null) {
            omdVar = new eod(this);
            this.n = omdVar;
        }
        return omdVar.listIterator(0);
    }

    @Override // efd
    public final int p(Object[] objArr) {
        omd omdVar = this.n;
        if (omdVar == null) {
            omdVar = new eod(this);
            this.n = omdVar;
        }
        return omdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
