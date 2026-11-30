// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a9f extends AbstractList implements l0f, RandomAccess {
    public final wze a;

    public a9f(wze wzeVar) {
        this.a = wzeVar;
    }

    @Override // l0f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // l0f
    public final void e(yre yreVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        lld lldVar = new lld((byte) 3);
        lldVar.b = this.a.iterator();
        return lldVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m8e m8eVar = new m8e((byte) 1);
        m8eVar.b = this.a.listIterator(i);
        return m8eVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // l0f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // l0f
    public final l0f zze() {
        return this;
    }
}
