// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class lqe extends AbstractList implements xde, RandomAccess {
    public final mde a;

    public lqe(mde mdeVar) {
        this.a = mdeVar;
    }

    @Override // xde
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        n3e n3eVar = new n3e((byte) 2);
        n3eVar.b = this.a.iterator();
        return n3eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        mqe mqeVar = new mqe((byte) 0);
        mqeVar.b = this.a.listIterator(i);
        return mqeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // xde
    public final xde j() {
        return this;
    }
}
