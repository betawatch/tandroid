// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cbf extends AbstractList implements l2f, RandomAccess {
    public final w1f a;

    public cbf(w1f w1fVar) {
        this.a = w1fVar;
    }

    @Override // l2f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // l2f
    public final void e(zte zteVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ond ondVar = new ond((byte) 3);
        ondVar.b = this.a.iterator();
        return ondVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        nae naeVar = new nae((byte) 1);
        naeVar.b = this.a.listIterator(i);
        return naeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // l2f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // l2f
    public final l2f zze() {
        return this;
    }
}
