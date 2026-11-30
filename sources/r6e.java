// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class r6e extends AbstractList implements cud, RandomAccess {
    public final qtd a;

    public r6e(qtd qtdVar) {
        this.a = qtdVar;
    }

    @Override // cud
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        tjd tjdVar = new tjd((byte) 2);
        tjdVar.b = this.a.iterator();
        return tjdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        s6e s6eVar = new s6e((byte) 0);
        s6eVar.b = this.a.listIterator(i);
        return s6eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // cud
    public final cud g() {
        return this;
    }
}
