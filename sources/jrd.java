// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jrd extends aqd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient jrd w;

    public jrd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static mtd E(Comparator comparator) {
        if (qsd.b == comparator) {
            return mtd.y;
        }
        rnd rndVar = lpd.n;
        return new mtd(ctd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final jrd descendingSet() {
        jrd jrdVar = this.w;
        if (jrdVar == null) {
            mtd mtdVar = (mtd) this;
            Comparator reverseOrder = Collections.reverseOrder(mtdVar.s);
            jrdVar = mtdVar.isEmpty() ? E(reverseOrder) : new mtd(mtdVar.x.y(), reverseOrder);
            this.w = jrdVar;
            jrdVar.w = this;
        }
        return jrdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final mtd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            q09.c();
            return null;
        }
        mtd mtdVar = (mtd) this;
        mtd H = mtdVar.H(mtdVar.G(obj, z), mtdVar.x.size());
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
        mtd mtdVar = (mtd) this;
        return mtdVar.H(0, mtdVar.F(obj, false));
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
        mtd mtdVar = (mtd) this;
        return mtdVar.H(mtdVar.G(obj, true), mtdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        mtd mtdVar = (mtd) this;
        return mtdVar.H(0, mtdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        mtd mtdVar = (mtd) this;
        return mtdVar.H(mtdVar.G(obj, z), mtdVar.x.size());
    }
}
