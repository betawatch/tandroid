// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ptf extends wsf {
    public final /* synthetic */ xtf s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptf(xtf xtfVar) {
        super((byte) 4);
        this.s = xtfVar;
    }

    @Override // wsf
    public final gsf B() {
        return new jtf(this);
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

    @Override // wsf, java.util.Collection, java.util.Set
    public final int hashCode() {
        return fch.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // v9f
    public final xce u() {
        return A().listIterator(0);
    }
}
