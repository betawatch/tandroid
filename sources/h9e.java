// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h9e extends o8e {
    public final /* synthetic */ p9e s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9e(p9e p9eVar) {
        super((byte) 4);
        this.s = p9eVar;
    }

    @Override // o8e
    public final z7e B() {
        return new b9e(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.s.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // o8e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return wrf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // qpd
    public final xsc u() {
        return A().listIterator(0);
    }
}
