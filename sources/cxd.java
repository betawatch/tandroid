// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cxd extends jwd {
    public final /* synthetic */ kxd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxd(kxd kxdVar) {
        super((byte) 4);
        this.s = kxdVar;
    }

    @Override // jwd
    public final tvd B() {
        return new wwd(this);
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

    @Override // jwd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return hff.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // gdd
    public final lic u() {
        return A().listIterator(0);
    }
}
