// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qdf extends AbstractList implements a5f, RandomAccess {
    public final l4f a;

    public qdf(l4f l4fVar) {
        this.a = l4fVar;
    }

    @Override // a5f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // a5f
    public final void e(nwe nweVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        cqd cqdVar = new cqd((byte) 3);
        cqdVar.b = this.a.iterator();
        return cqdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        bde bdeVar = new bde((byte) 1);
        bdeVar.b = this.a.listIterator(i);
        return bdeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // a5f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // a5f
    public final a5f zze() {
        return this;
    }
}
