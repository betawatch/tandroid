// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dhe extends zfe {
    public final transient qid s;
    public final transient Object[] w;
    public final transient int x;

    public dhe(qid qidVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = qidVar;
        this.w = objArr;
        this.x = i;
    }

    public final dfe A() {
        return new xge(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        dfe dfeVar = this.n;
        if (dfeVar == null) {
            dfeVar = A();
            this.n = dfeVar;
        }
        return dfeVar.listIterator(0);
    }

    @Override // tad
    public final int p(Object[] objArr) {
        dfe dfeVar = this.n;
        if (dfeVar == null) {
            dfeVar = A();
            this.n = dfeVar;
        }
        return dfeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
