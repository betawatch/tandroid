// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jwd extends qvd {
    public final /* synthetic */ rwd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwd(rwd rwdVar) {
        super((byte) 4);
        this.s = rwdVar;
    }

    @Override // qvd
    public final bvd B() {
        return new dwd(this);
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

    @Override // qvd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return mef.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // ncd
    public final rhc u() {
        return A().listIterator(0);
    }
}
