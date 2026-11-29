// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class frd extends mqd {
    public final /* synthetic */ nrd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frd(nrd nrdVar) {
        super((byte) 4);
        this.s = nrdVar;
    }

    @Override // mqd
    public final xpd B() {
        return new zqd(this);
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

    @Override // mqd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return e9f.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // k7d
    public final xcc u() {
        return A().listIterator(0);
    }
}
