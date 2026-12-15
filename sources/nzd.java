// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class nzd extends eyd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient nzd w;

    public nzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static q1e E(Comparator comparator) {
        if (u0e.b == comparator) {
            return q1e.y;
        }
        uvd uvdVar = oxd.n;
        return new q1e(g1e.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final nzd descendingSet() {
        nzd nzdVar = this.w;
        if (nzdVar == null) {
            q1e q1eVar = (q1e) this;
            Comparator reverseOrder = Collections.reverseOrder(q1eVar.s);
            nzdVar = q1eVar.isEmpty() ? E(reverseOrder) : new q1e(q1eVar.x.y(), reverseOrder);
            this.w = nzdVar;
            nzdVar.w = this;
        }
        return nzdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final q1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            id8.h();
            return null;
        }
        q1e q1eVar = (q1e) this;
        q1e H = q1eVar.H(q1eVar.G(obj, z), q1eVar.x.size());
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
        q1e q1eVar = (q1e) this;
        return q1eVar.H(0, q1eVar.F(obj, false));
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
        q1e q1eVar = (q1e) this;
        return q1eVar.H(q1eVar.G(obj, true), q1eVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        q1e q1eVar = (q1e) this;
        return q1eVar.H(0, q1eVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        q1e q1eVar = (q1e) this;
        return q1eVar.H(q1eVar.G(obj, z), q1eVar.x.size());
    }
}
