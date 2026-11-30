// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lsd extends srd {
    public final /* synthetic */ tsd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsd(tsd tsdVar) {
        super((byte) 4);
        this.s = tsdVar;
    }

    @Override // srd
    public final drd B() {
        return new fsd(this);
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

    @Override // srd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return maf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // q8d
    public final tdc u() {
        return A().listIterator(0);
    }
}
