// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class daf extends AbstractList implements o1f, RandomAccess {
    public final z0f a;

    public daf(z0f z0fVar) {
        this.a = z0fVar;
    }

    @Override // o1f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // o1f
    public final void e(bte bteVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        pmd pmdVar = new pmd((byte) 3);
        pmdVar.b = this.a.iterator();
        return pmdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        p9e p9eVar = new p9e((byte) 1);
        p9eVar.b = this.a.listIterator(i);
        return p9eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // o1f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // o1f
    public final o1f zze() {
        return this;
    }
}
