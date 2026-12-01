// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qtd extends xsd {
    public final /* synthetic */ ytd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qtd(ytd ytdVar) {
        super((byte) 4);
        this.s = ytdVar;
    }

    @Override // xsd
    public final hsd B() {
        return new ktd(this);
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

    @Override // xsd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return qbf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // u9d
    public final afc u() {
        return A().listIterator(0);
    }
}
