// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class c5h extends AbstractList implements osg, RandomAccess {
    public final dsg a;

    public c5h(dsg dsgVar) {
        this.a = dsgVar;
    }

    @Override // osg
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        fig figVar = new fig((byte) 2);
        figVar.b = this.a.iterator();
        return figVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        d5h d5hVar = new d5h((byte) 0);
        d5hVar.b = this.a.listIterator(i);
        return d5hVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // osg
    public final osg j() {
        return this;
    }
}
