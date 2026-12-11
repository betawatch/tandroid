// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class lxd extends cwd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient lxd w;

    public lxd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static nzd E(Comparator comparator) {
        if (syd.b == comparator) {
            return nzd.y;
        }
        ttd ttdVar = nvd.n;
        return new nzd(ezd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final lxd descendingSet() {
        lxd lxdVar = this.w;
        if (lxdVar == null) {
            nzd nzdVar = (nzd) this;
            Comparator reverseOrder = Collections.reverseOrder(nzdVar.s);
            lxdVar = nzdVar.isEmpty() ? E(reverseOrder) : new nzd(nzdVar.x.y(), reverseOrder);
            this.w = lxdVar;
            lxdVar.w = this;
        }
        return lxdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final nzd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            dc8.i();
            return null;
        }
        nzd nzdVar = (nzd) this;
        nzd H = nzdVar.H(nzdVar.G(obj, z), nzdVar.x.size());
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
        nzd nzdVar = (nzd) this;
        return nzdVar.H(0, nzdVar.F(obj, false));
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
        nzd nzdVar = (nzd) this;
        return nzdVar.H(nzdVar.G(obj, true), nzdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        nzd nzdVar = (nzd) this;
        return nzdVar.H(0, nzdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        nzd nzdVar = (nzd) this;
        return nzdVar.H(nzdVar.G(obj, z), nzdVar.x.size());
    }
}
