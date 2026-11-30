// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i7f extends AbstractList implements sye, RandomAccess {
    public final dye a;

    public i7f(dye dyeVar) {
        this.a = dyeVar;
    }

    @Override // sye
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // sye
    public final void e(gqe gqeVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        tjd tjdVar = new tjd((byte) 3);
        tjdVar.b = this.a.iterator();
        return tjdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        s6e s6eVar = new s6e((byte) 1);
        s6eVar.b = this.a.listIterator(i);
        return s6eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // sye
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // sye
    public final sye zze() {
        return this;
    }
}
