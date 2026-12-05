// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ewd extends lvd {
    public final /* synthetic */ mwd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewd(mwd mwdVar) {
        super((byte) 4);
        this.s = mwdVar;
    }

    @Override // lvd
    public final wud B() {
        return new yvd(this);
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

    @Override // lvd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return gef.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // hcd
    public final khc u() {
        return A().listIterator(0);
    }
}
