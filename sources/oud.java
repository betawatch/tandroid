// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class oud extends vtd {
    public final /* synthetic */ wud s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oud(wud wudVar) {
        super((byte) 4);
        this.s = wudVar;
    }

    @Override // vtd
    public final gtd B() {
        return new iud(this);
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

    @Override // vtd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return pcf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // sad
    public final vfc u() {
        return A().listIterator(0);
    }
}
