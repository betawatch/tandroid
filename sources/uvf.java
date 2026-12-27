// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class uvf extends luf implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient uvf w;

    public uvf(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static yxf E(Comparator comparator) {
        if (bxf.b == comparator) {
            return yxf.y;
        }
        bsf bsfVar = vtf.n;
        return new yxf(nxf.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final uvf descendingSet() {
        uvf uvfVar = this.w;
        if (uvfVar == null) {
            yxf yxfVar = (yxf) this;
            Comparator reverseOrder = Collections.reverseOrder(yxfVar.s);
            uvfVar = yxfVar.isEmpty() ? E(reverseOrder) : new yxf(yxfVar.x.y(), reverseOrder);
            this.w = uvfVar;
            uvfVar.w = this;
        }
        return uvfVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final yxf subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            lf8.d();
            return null;
        }
        yxf yxfVar = (yxf) this;
        yxf H = yxfVar.H(yxfVar.G(obj, z), yxfVar.x.size());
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
        yxf yxfVar = (yxf) this;
        return yxfVar.H(0, yxfVar.F(obj, false));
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
        yxf yxfVar = (yxf) this;
        return yxfVar.H(yxfVar.G(obj, true), yxfVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        yxf yxfVar = (yxf) this;
        return yxfVar.H(0, yxfVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        yxf yxfVar = (yxf) this;
        return yxfVar.H(yxfVar.G(obj, z), yxfVar.x.size());
    }
}
