// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mff extends AbstractList implements w6f, RandomAccess {
    public final h6f a;

    public mff(h6f h6fVar) {
        this.a = h6fVar;
    }

    @Override // w6f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // w6f
    public final void e(kye kyeVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        zrd zrdVar = new zrd((byte) 3);
        zrdVar.b = this.a.iterator();
        return zrdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        yee yeeVar = new yee((byte) 1);
        yeeVar.b = this.a.listIterator(i);
        return yeeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // w6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // w6f
    public final w6f zze() {
        return this;
    }
}
