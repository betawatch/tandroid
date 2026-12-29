// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sbh extends oah {
    public final transient idg s;
    public final transient Object[] w;
    public final transient int x;

    public sbh(idg idgVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = idgVar;
        this.w = objArr;
        this.x = i;
    }

    public final s9h A() {
        return new mbh(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        s9h s9hVar = this.n;
        if (s9hVar == null) {
            s9hVar = A();
            this.n = s9hVar;
        }
        return s9hVar.listIterator(0);
    }

    @Override // o5g
    public final int p(Object[] objArr) {
        s9h s9hVar = this.n;
        if (s9hVar == null) {
            s9hVar = A();
            this.n = s9hVar;
        }
        return s9hVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
