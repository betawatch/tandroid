// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class mce extends dbe implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient mce w;

    public mce(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ree E(Comparator comparator) {
        if (ude.b == comparator) {
            return ree.y;
        }
        u8e u8eVar = oae.n;
        return new ree(gee.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final mce descendingSet() {
        mce mceVar = this.w;
        if (mceVar == null) {
            ree reeVar = (ree) this;
            Comparator reverseOrder = Collections.reverseOrder(reeVar.s);
            mceVar = reeVar.isEmpty() ? E(reverseOrder) : new ree(reeVar.x.y(), reverseOrder);
            this.w = mceVar;
            mceVar.w = this;
        }
        return mceVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final ree subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            qf8.d();
            return null;
        }
        ree reeVar = (ree) this;
        ree H = reeVar.H(reeVar.G(obj, z), reeVar.x.size());
        return H.H(0, H.F(obj2, z2));
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.s;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final java.util.SortedSet headSet(Object obj) {
        obj.getClass();
        ree reeVar = (ree) this;
        return reeVar.H(0, reeVar.F(obj, false));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ java.util.SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final java.util.SortedSet tailSet(Object obj) {
        obj.getClass();
        ree reeVar = (ree) this;
        return reeVar.H(reeVar.G(obj, true), reeVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ree reeVar = (ree) this;
        return reeVar.H(0, reeVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ree reeVar = (ree) this;
        return reeVar.H(reeVar.G(obj, z), reeVar.x.size());
    }
}
