// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class evd extends vtd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient evd w;

    public evd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static hxd E(Comparator comparator) {
        if (lwd.b == comparator) {
            return hxd.y;
        }
        mrd mrdVar = gtd.n;
        return new hxd(xwd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final evd descendingSet() {
        evd evdVar = this.w;
        if (evdVar == null) {
            hxd hxdVar = (hxd) this;
            Comparator reverseOrder = Collections.reverseOrder(hxdVar.s);
            evdVar = hxdVar.isEmpty() ? E(reverseOrder) : new hxd(hxdVar.x.y(), reverseOrder);
            this.w = evdVar;
            evdVar.w = this;
        }
        return evdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final hxd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            zf8.d();
            return null;
        }
        hxd hxdVar = (hxd) this;
        hxd H = hxdVar.H(hxdVar.G(obj, z), hxdVar.x.size());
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
        hxd hxdVar = (hxd) this;
        return hxdVar.H(0, hxdVar.F(obj, false));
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
        hxd hxdVar = (hxd) this;
        return hxdVar.H(hxdVar.G(obj, true), hxdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        hxd hxdVar = (hxd) this;
        return hxdVar.H(0, hxdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        hxd hxdVar = (hxd) this;
        return hxdVar.H(hxdVar.G(obj, z), hxdVar.x.size());
    }
}
