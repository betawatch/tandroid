// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ntd extends zqd {
    public final transient dld h;
    public final transient Object[] n;
    public final transient boolean r;

    public ntd(dld dldVar, Object[] objArr) {
        super((byte) 1);
        this.h = dldVar;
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

    @Override // wmd
    public final int h(Object[] objArr) {
        mqd mqdVar = this.f;
        if (mqdVar == null) {
            mqdVar = new jtd(this);
            this.f = mqdVar;
        }
        return mqdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        mqd mqdVar = this.f;
        if (mqdVar == null) {
            mqdVar = new jtd(this);
            this.f = mqdVar;
        }
        return mqdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
