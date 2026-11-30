// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class btd extends srd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient btd w;

    public btd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static evd E(Comparator comparator) {
        if (iud.b == comparator) {
            return evd.y;
        }
        jpd jpdVar = drd.n;
        return new evd(uud.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final btd descendingSet() {
        btd btdVar = this.w;
        if (btdVar == null) {
            evd evdVar = (evd) this;
            Comparator reverseOrder = Collections.reverseOrder(evdVar.s);
            btdVar = evdVar.isEmpty() ? E(reverseOrder) : new evd(evdVar.x.y(), reverseOrder);
            this.w = btdVar;
            btdVar.w = this;
        }
        return btdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final evd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            vd8.d();
            return null;
        }
        evd evdVar = (evd) this;
        evd H = evdVar.H(evdVar.G(obj, z), evdVar.x.size());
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
        evd evdVar = (evd) this;
        return evdVar.H(0, evdVar.F(obj, false));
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
        evd evdVar = (evd) this;
        return evdVar.H(evdVar.G(obj, true), evdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        evd evdVar = (evd) this;
        return evdVar.H(0, evdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        evd evdVar = (evd) this;
        return evdVar.H(evdVar.G(obj, z), evdVar.x.size());
    }
}
