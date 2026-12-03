// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
