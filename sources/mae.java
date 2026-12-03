// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class mae extends AbstractList implements xxd, RandomAccess {
    public final mxd a;

    public mae(mxd mxdVar) {
        this.a = mxdVar;
    }

    @Override // xxd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ond ondVar = new ond((byte) 2);
        ondVar.b = this.a.iterator();
        return ondVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        nae naeVar = new nae((byte) 0);
        naeVar.b = this.a.listIterator(i);
        return naeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // xxd
    public final xxd g() {
        return this;
    }
}
