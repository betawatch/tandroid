// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class m9g extends AbstractList implements ywf, RandomAccess {
    public final nwf a;

    public m9g(nwf nwfVar) {
        this.a = nwfVar;
    }

    @Override // ywf
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        omf omfVar = new omf((byte) 2);
        omfVar.b = this.a.iterator();
        return omfVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        n9g n9gVar = new n9g((byte) 0);
        n9gVar.b = this.a.listIterator(i);
        return n9gVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // ywf
    public final ywf j() {
        return this;
    }
}
