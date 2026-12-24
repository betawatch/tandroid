// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class iie extends AbstractList implements t5e, RandomAccess {
    public final h5e a;

    public iie(h5e h5eVar) {
        this.a = h5eVar;
    }

    @Override // t5e
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        jvd jvdVar = new jvd((byte) 2);
        jvdVar.b = this.a.iterator();
        return jvdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        jie jieVar = new jie((byte) 0);
        jieVar.b = this.a.listIterator(i);
        return jieVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // t5e
    public final t5e h() {
        return this;
    }
}
