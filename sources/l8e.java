// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class l8e extends AbstractList implements uvd, RandomAccess {
    public final jvd a;

    public l8e(jvd jvdVar) {
        this.a = jvdVar;
    }

    @Override // uvd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        lld lldVar = new lld((byte) 2);
        lldVar.b = this.a.iterator();
        return lldVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m8e m8eVar = new m8e((byte) 0);
        m8eVar.b = this.a.listIterator(i);
        return m8eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // uvd
    public final uvd g() {
        return this;
    }
}
