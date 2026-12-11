// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class trd extends nod {
    public final transient vkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public trd(vkd vkdVar, Object[] objArr) {
        super((byte) 0);
        this.h = vkdVar;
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

    @Override // pmd
    public final int h(Object[] objArr) {
        snd sndVar = this.f;
        if (sndVar == null) {
            sndVar = new ord(this);
            this.f = sndVar;
        }
        return sndVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        snd sndVar = this.f;
        if (sndVar == null) {
            sndVar = new ord(this);
            this.f = sndVar;
        }
        return sndVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
