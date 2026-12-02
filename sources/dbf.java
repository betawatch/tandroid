// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dbf extends AbstractList implements m2f, RandomAccess {
    public final x1f a;

    public dbf(x1f x1fVar) {
        this.a = x1fVar;
    }

    @Override // m2f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // m2f
    public final void e(aue aueVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        pnd pndVar = new pnd((byte) 3);
        pndVar.b = this.a.iterator();
        return pndVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        oae oaeVar = new oae((byte) 1);
        oaeVar.b = this.a.listIterator(i);
        return oaeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // m2f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // m2f
    public final m2f zze() {
        return this;
    }
}
