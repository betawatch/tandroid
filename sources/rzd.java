// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class rzd extends iyd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient rzd w;

    public rzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static u1e E(Comparator comparator) {
        if (y0e.b == comparator) {
            return u1e.y;
        }
        yvd yvdVar = sxd.n;
        return new u1e(k1e.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final rzd descendingSet() {
        rzd rzdVar = this.w;
        if (rzdVar == null) {
            u1e u1eVar = (u1e) this;
            Comparator reverseOrder = Collections.reverseOrder(u1eVar.s);
            rzdVar = u1eVar.isEmpty() ? E(reverseOrder) : new u1e(u1eVar.x.y(), reverseOrder);
            this.w = rzdVar;
            rzdVar.w = this;
        }
        return rzdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final u1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            ld8.h();
            return null;
        }
        u1e u1eVar = (u1e) this;
        u1e H = u1eVar.H(u1eVar.G(obj, z), u1eVar.x.size());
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
        u1e u1eVar = (u1e) this;
        return u1eVar.H(0, u1eVar.F(obj, false));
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
        u1e u1eVar = (u1e) this;
        return u1eVar.H(u1eVar.G(obj, true), u1eVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        u1e u1eVar = (u1e) this;
        return u1eVar.H(0, u1eVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        u1e u1eVar = (u1e) this;
        return u1eVar.H(u1eVar.G(obj, z), u1eVar.x.size());
    }
}
