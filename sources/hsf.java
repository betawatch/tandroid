// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hsf extends AbstractList implements sjf, RandomAccess {
    public final djf a;

    public hsf(djf djfVar) {
        this.a = djfVar;
    }

    @Override // sjf
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // sjf
    public final void f(gbf gbfVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        w4e w4eVar = new w4e((byte) 3);
        w4eVar.b = this.a.iterator();
        return w4eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        vre vreVar = new vre((byte) 1);
        vreVar.b = this.a.listIterator(i);
        return vreVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // sjf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // sjf
    public final sjf zze() {
        return this;
    }
}
