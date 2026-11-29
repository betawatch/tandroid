// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class u7f extends AbstractList implements eze, RandomAccess {
    public final pye a;

    public u7f(pye pyeVar) {
        this.a = pyeVar;
    }

    @Override // eze
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // eze
    public final void e(sqe sqeVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        fkd fkdVar = new fkd((byte) 3);
        fkdVar.b = this.a.iterator();
        return fkdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        g7e g7eVar = new g7e((byte) 1);
        g7eVar.b = this.a.listIterator(i);
        return g7eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // eze
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // eze
    public final eze zze() {
        return this;
    }
}
