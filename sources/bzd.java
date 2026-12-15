// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bzd extends iyd {
    public final /* synthetic */ jzd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzd(jzd jzdVar) {
        super((byte) 4);
        this.s = jzdVar;
    }

    @Override // iyd
    public final sxd B() {
        return new vyd(this);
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

    @Override // iyd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return ghf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // efd
    public final fkc u() {
        return A().listIterator(0);
    }
}
