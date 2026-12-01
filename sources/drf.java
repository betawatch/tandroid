// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class drf extends bnf {
    public final transient rhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public drf(rhd rhdVar, Object[] objArr) {
        super((byte) 2);
        this.h = rhdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // jjd
    public final int h(Object[] objArr) {
        ohf ohfVar = this.f;
        if (ohfVar == null) {
            ohfVar = new rqf(this);
            this.f = ohfVar;
        }
        return ohfVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ohf ohfVar = this.f;
        if (ohfVar == null) {
            ohfVar = new rqf(this);
            this.f = ohfVar;
        }
        return ohfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
