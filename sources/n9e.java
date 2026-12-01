// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class n9e extends AbstractList implements xwd, RandomAccess {
    public final mwd a;

    public n9e(mwd mwdVar) {
        this.a = mwdVar;
    }

    @Override // xwd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        omd omdVar = new omd((byte) 2);
        omdVar.b = this.a.iterator();
        return omdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        o9e o9eVar = new o9e((byte) 0);
        o9eVar.b = this.a.listIterator(i);
        return o9eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // xwd
    public final xwd g() {
        return this;
    }
}
