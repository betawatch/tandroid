// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nyd extends uxd {
    public final /* synthetic */ vyd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nyd(vyd vydVar) {
        super((byte) 4);
        this.s = vydVar;
    }

    @Override // uxd
    public final exd B() {
        return new hyd(this);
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

    @Override // uxd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return sgf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // red
    public final ujc u() {
        return A().listIterator(0);
    }
}
