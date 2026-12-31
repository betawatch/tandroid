// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uwg extends bwg {
    public final /* synthetic */ bxg s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwg(bxg bxgVar) {
        super((byte) 4);
        this.s = bxgVar;
    }

    @Override // bwg
    public final mvg B() {
        return new owg(this);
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

    @Override // bwg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return bii.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // edg
    public final vgf u() {
        return A().listIterator(0);
    }
}
