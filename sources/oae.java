// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oae extends v9e {
    public final /* synthetic */ wae s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oae(wae waeVar) {
        super((byte) 4);
        this.s = waeVar;
    }

    @Override // v9e
    public final f9e B() {
        return new iae(this);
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

    @Override // v9e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return btf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // vqd
    public final wtc u() {
        return A().listIterator(0);
    }
}
