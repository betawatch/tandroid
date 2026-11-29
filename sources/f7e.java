// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class f7e extends AbstractList implements oud, RandomAccess {
    public final cud a;

    public f7e(cud cudVar) {
        this.a = cudVar;
    }

    @Override // oud
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        fkd fkdVar = new fkd((byte) 2);
        fkdVar.b = this.a.iterator();
        return fkdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        g7e g7eVar = new g7e((byte) 0);
        g7eVar.b = this.a.listIterator(i);
        return g7eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // oud
    public final oud g() {
        return this;
    }
}
