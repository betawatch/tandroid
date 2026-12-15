// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class dzd extends uxd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient dzd w;

    public dzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static g1e E(Comparator comparator) {
        if (k0e.b == comparator) {
            return g1e.y;
        }
        kvd kvdVar = exd.n;
        return new g1e(w0e.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final dzd descendingSet() {
        dzd dzdVar = this.w;
        if (dzdVar == null) {
            g1e g1eVar = (g1e) this;
            Comparator reverseOrder = Collections.reverseOrder(g1eVar.s);
            dzdVar = g1eVar.isEmpty() ? E(reverseOrder) : new g1e(g1eVar.x.y(), reverseOrder);
            this.w = dzdVar;
            dzdVar.w = this;
        }
        return dzdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final g1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            fd8.h();
            return null;
        }
        g1e g1eVar = (g1e) this;
        g1e H = g1eVar.H(g1eVar.G(obj, z), g1eVar.x.size());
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
        g1e g1eVar = (g1e) this;
        return g1eVar.H(0, g1eVar.F(obj, false));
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
        g1e g1eVar = (g1e) this;
        return g1eVar.H(g1eVar.G(obj, true), g1eVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        g1e g1eVar = (g1e) this;
        return g1eVar.H(0, g1eVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        g1e g1eVar = (g1e) this;
        return g1eVar.H(g1eVar.G(obj, z), g1eVar.x.size());
    }
}
