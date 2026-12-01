// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fud extends wsd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient fud w;

    public fud(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static hwd E(Comparator comparator) {
        if (mvd.b == comparator) {
            return hwd.y;
        }
        mqd mqdVar = gsd.n;
        return new hwd(yvd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final fud descendingSet() {
        fud fudVar = this.w;
        if (fudVar == null) {
            hwd hwdVar = (hwd) this;
            Comparator reverseOrder = Collections.reverseOrder(hwdVar.s);
            fudVar = hwdVar.isEmpty() ? E(reverseOrder) : new hwd(hwdVar.x.y(), reverseOrder);
            this.w = fudVar;
            fudVar.w = this;
        }
        return fudVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final hwd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            ze8.d();
            return null;
        }
        hwd hwdVar = (hwd) this;
        hwd H = hwdVar.H(hwdVar.G(obj, z), hwdVar.x.size());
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
        hwd hwdVar = (hwd) this;
        return hwdVar.H(0, hwdVar.F(obj, false));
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
        hwd hwdVar = (hwd) this;
        return hwdVar.H(hwdVar.G(obj, true), hwdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        hwd hwdVar = (hwd) this;
        return hwdVar.H(0, hwdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        hwd hwdVar = (hwd) this;
        return hwdVar.H(hwdVar.G(obj, z), hwdVar.x.size());
    }
}
