// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class b3e extends s1e implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient b3e w;

    public b3e(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static d5e E(Comparator comparator) {
        if (i4e.b == comparator) {
            return d5e.y;
        }
        izd izdVar = d1e.n;
        return new d5e(u4e.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final b3e descendingSet() {
        b3e b3eVar = this.w;
        if (b3eVar == null) {
            d5e d5eVar = (d5e) this;
            Comparator reverseOrder = Collections.reverseOrder(d5eVar.s);
            b3eVar = d5eVar.isEmpty() ? E(reverseOrder) : new d5e(d5eVar.x.y(), reverseOrder);
            this.w = b3eVar;
            b3eVar.w = this;
        }
        return b3eVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final d5e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            ze8.h();
            return null;
        }
        d5e d5eVar = (d5e) this;
        d5e H = d5eVar.H(d5eVar.G(obj, z), d5eVar.x.size());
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
        d5e d5eVar = (d5e) this;
        return d5eVar.H(0, d5eVar.F(obj, false));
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
        d5e d5eVar = (d5e) this;
        return d5eVar.H(d5eVar.G(obj, true), d5eVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        d5e d5eVar = (d5e) this;
        return d5eVar.H(0, d5eVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        d5e d5eVar = (d5e) this;
        return d5eVar.H(d5eVar.G(obj, z), d5eVar.x.size());
    }
}
