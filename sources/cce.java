// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class cce extends AbstractList implements nzd, RandomAccess {
    public final czd a;

    public cce(czd czdVar) {
        this.a = czdVar;
    }

    @Override // nzd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        epd epdVar = new epd((byte) 2);
        epdVar.b = this.a.iterator();
        return epdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        dce dceVar = new dce((byte) 0);
        dceVar.b = this.a.listIterator(i);
        return dceVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // nzd
    public final nzd g() {
        return this;
    }
}
