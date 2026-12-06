// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class hce extends AbstractList implements rzd, RandomAccess {
    public final gzd a;

    public hce(gzd gzdVar) {
        this.a = gzdVar;
    }

    @Override // rzd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        jpd jpdVar = new jpd((byte) 2);
        jpdVar.b = this.a.iterator();
        return jpdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ice iceVar = new ice((byte) 0);
        iceVar.b = this.a.listIterator(i);
        return iceVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // rzd
    public final rzd g() {
        return this;
    }
}
