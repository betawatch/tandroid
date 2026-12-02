// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class npd extends hmd {
    public final transient qid h;
    public final transient Object[] n;
    public final transient boolean r;

    public npd(qid qidVar, Object[] objArr) {
        super((byte) 0);
        this.h = qidVar;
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

    @Override // jkd
    public final int h(Object[] objArr) {
        mld mldVar = this.f;
        if (mldVar == null) {
            mldVar = new ipd(this);
            this.f = mldVar;
        }
        return mldVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        mld mldVar = this.f;
        if (mldVar == null) {
            mldVar = new ipd(this);
            this.f = mldVar;
        }
        return mldVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
