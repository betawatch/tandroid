// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class idf extends AbstractList implements r4f, RandomAccess {
    public final c4f a;

    public idf(c4f c4fVar) {
        this.a = c4fVar;
    }

    @Override // r4f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // r4f
    public final void e(fwe fweVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        vpd vpdVar = new vpd((byte) 3);
        vpdVar.b = this.a.iterator();
        return vpdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        uce uceVar = new uce((byte) 1);
        uceVar.b = this.a.listIterator(i);
        return uceVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // r4f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // r4f
    public final r4f zze() {
        return this;
    }
}
