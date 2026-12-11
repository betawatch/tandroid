// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class tce extends AbstractList implements d0e, RandomAccess {
    public final szd a;

    public tce(szd szdVar) {
        this.a = szdVar;
    }

    @Override // d0e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        vpd vpdVar = new vpd((byte) 2);
        vpdVar.b = this.a.iterator();
        return vpdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        uce uceVar = new uce((byte) 0);
        uceVar.b = this.a.listIterator(i);
        return uceVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // d0e
    public final d0e g() {
        return this;
    }
}
