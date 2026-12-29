// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fpg extends mog {
    public final /* synthetic */ npg s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpg(npg npgVar) {
        super((byte) 4);
        this.s = npgVar;
    }

    @Override // mog
    public final xng B() {
        return new zog(this);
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

    @Override // mog, java.util.Collection, java.util.Set
    public final int hashCode() {
        return f8i.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // o5g
    public final s8f u() {
        return A().listIterator(0);
    }
}
