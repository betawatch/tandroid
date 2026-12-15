// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class aff extends AbstractList implements k6f, RandomAccess {
    public final v5f a;

    public aff(v5f v5fVar) {
        this.a = v5fVar;
    }

    @Override // k6f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // k6f
    public final void e(yxe yxeVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        nrd nrdVar = new nrd((byte) 3);
        nrdVar.b = this.a.iterator();
        return nrdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        mee meeVar = new mee((byte) 1);
        meeVar.b = this.a.listIterator(i);
        return meeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // k6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // k6f
    public final k6f zze() {
        return this;
    }
}
