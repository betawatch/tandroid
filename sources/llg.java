// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class llg extends skg {
    public final /* synthetic */ tlg s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llg(tlg tlgVar) {
        super((byte) 4);
        this.s = tlgVar;
    }

    @Override // skg
    public final dkg B() {
        return new flg(this);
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

    @Override // skg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return n4i.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // u1g
    public final b5f u() {
        return A().listIterator(0);
    }
}
