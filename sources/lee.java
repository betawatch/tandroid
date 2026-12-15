// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class lee extends AbstractList implements w1e, RandomAccess {
    public final l1e a;

    public lee(l1e l1eVar) {
        this.a = l1eVar;
    }

    @Override // w1e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        nrd nrdVar = new nrd((byte) 2);
        nrdVar.b = this.a.iterator();
        return nrdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        mee meeVar = new mee((byte) 0);
        meeVar.b = this.a.listIterator(i);
        return meeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // w1e
    public final w1e g() {
        return this;
    }
}
