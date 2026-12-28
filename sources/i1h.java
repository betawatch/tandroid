// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class i1h extends AbstractList implements uog, RandomAccess {
    public final kog a;

    public i1h(kog kogVar) {
        this.a = kogVar;
    }

    @Override // uog
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        leg legVar = new leg((byte) 2);
        legVar.b = this.a.iterator();
        return legVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        j1h j1hVar = new j1h((byte) 0);
        j1hVar.b = this.a.listIterator(i);
        return j1hVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // uog
    public final uog j() {
        return this;
    }
}
