// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ebe extends v9e implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient ebe w;

    public ebe(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static jde E(Comparator comparator) {
        if (lce.b == comparator) {
            return jde.y;
        }
        l7e l7eVar = f9e.n;
        return new jde(xce.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final ebe descendingSet() {
        ebe ebeVar = this.w;
        if (ebeVar == null) {
            jde jdeVar = (jde) this;
            Comparator reverseOrder = Collections.reverseOrder(jdeVar.s);
            ebeVar = jdeVar.isEmpty() ? E(reverseOrder) : new jde(jdeVar.x.y(), reverseOrder);
            this.w = ebeVar;
            ebeVar.w = this;
        }
        return ebeVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final jde subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            qe8.d();
            return null;
        }
        jde jdeVar = (jde) this;
        jde H = jdeVar.H(jdeVar.G(obj, z), jdeVar.x.size());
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
        jde jdeVar = (jde) this;
        return jdeVar.H(0, jdeVar.F(obj, false));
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
        jde jdeVar = (jde) this;
        return jdeVar.H(jdeVar.G(obj, true), jdeVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        jde jdeVar = (jde) this;
        return jdeVar.H(0, jdeVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        jde jdeVar = (jde) this;
        return jdeVar.H(jdeVar.G(obj, z), jdeVar.x.size());
    }
}
