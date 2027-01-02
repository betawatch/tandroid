// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nwg extends uvg {
    public final /* synthetic */ uwg s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwg(uwg uwgVar) {
        super((byte) 4);
        this.s = uwgVar;
    }

    @Override // uvg
    public final fvg B() {
        return new hwg(this);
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

    @Override // uvg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return bki.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // adg
    public final ugf u() {
        return A().listIterator(0);
    }
}
