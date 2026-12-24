// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class l2e extends s1e {
    public final /* synthetic */ t2e s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2e(t2e t2eVar) {
        super((byte) 4);
        this.s = t2eVar;
    }

    @Override // s1e
    public final d1e B() {
        return new f2e(this);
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

    @Override // s1e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return lkf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // oid
    public final xmc u() {
        return A().listIterator(0);
    }
}
