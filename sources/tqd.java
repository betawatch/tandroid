// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tqd extends aqd {
    public final /* synthetic */ brd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqd(brd brdVar) {
        super((byte) 4);
        this.s = brdVar;
    }

    @Override // aqd
    public final lpd B() {
        return new nqd(this);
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

    @Override // aqd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return s8f.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // y6d
    public final mcc u() {
        return A().listIterator(0);
    }
}
