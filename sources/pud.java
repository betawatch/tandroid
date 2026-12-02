// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pud extends wtd {
    public final /* synthetic */ xud s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pud(xud xudVar) {
        super((byte) 4);
        this.s = xudVar;
    }

    @Override // wtd
    public final htd B() {
        return new jud(this);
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

    @Override // wtd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return qcf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // tad
    public final vfc u() {
        return A().listIterator(0);
    }
}
