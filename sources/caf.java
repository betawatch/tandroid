// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class caf extends AbstractList implements n1f, RandomAccess {
    public final y0f a;

    public caf(y0f y0fVar) {
        this.a = y0fVar;
    }

    @Override // n1f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // n1f
    public final void e(ate ateVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        omd omdVar = new omd((byte) 3);
        omdVar.b = this.a.iterator();
        return omdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        o9e o9eVar = new o9e((byte) 1);
        o9eVar.b = this.a.listIterator(i);
        return o9eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // n1f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // n1f
    public final n1f zze() {
        return this;
    }
}
