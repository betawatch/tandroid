// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ptd extends wsd {
    public final /* synthetic */ xtd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptd(xtd xtdVar) {
        super((byte) 4);
        this.s = xtdVar;
    }

    @Override // wsd
    public final gsd B() {
        return new jtd(this);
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

    @Override // wsd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return pbf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // t9d
    public final yec u() {
        return A().listIterator(0);
    }
}
