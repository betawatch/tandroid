// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class pzd extends gyd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient pzd w;

    public pzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static s1e E(Comparator comparator) {
        if (w0e.b == comparator) {
            return s1e.y;
        }
        wvd wvdVar = qxd.n;
        return new s1e(i1e.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final pzd descendingSet() {
        pzd pzdVar = this.w;
        if (pzdVar == null) {
            s1e s1eVar = (s1e) this;
            Comparator reverseOrder = Collections.reverseOrder(s1eVar.s);
            pzdVar = s1eVar.isEmpty() ? E(reverseOrder) : new s1e(s1eVar.x.y(), reverseOrder);
            this.w = pzdVar;
            pzdVar.w = this;
        }
        return pzdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final s1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            jd8.h();
            return null;
        }
        s1e s1eVar = (s1e) this;
        s1e H = s1eVar.H(s1eVar.G(obj, z), s1eVar.x.size());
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
        s1e s1eVar = (s1e) this;
        return s1eVar.H(0, s1eVar.F(obj, false));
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
        s1e s1eVar = (s1e) this;
        return s1eVar.H(s1eVar.G(obj, true), s1eVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        s1e s1eVar = (s1e) this;
        return s1eVar.H(0, s1eVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        s1e s1eVar = (s1e) this;
        return s1eVar.H(s1eVar.G(obj, z), s1eVar.x.size());
    }
}
