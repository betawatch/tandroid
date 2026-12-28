// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v1i extends AbstractList implements fth, RandomAccess {
    public final qsh a;

    public v1i(qsh qshVar) {
        this.a = qshVar;
    }

    @Override // fth
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // fth
    public final void f(tkh tkhVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        leg legVar = new leg((byte) 3);
        legVar.b = this.a.iterator();
        return legVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        j1h j1hVar = new j1h((byte) 1);
        j1hVar.b = this.a.listIterator(i);
        return j1hVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // fth
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // fth
    public final fth zze() {
        return this;
    }
}
