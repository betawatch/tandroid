// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class fvd extends wtd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient fvd w;

    public fvd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ixd E(Comparator comparator) {
        if (mwd.b == comparator) {
            return ixd.y;
        }
        nrd nrdVar = htd.n;
        return new ixd(ywd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final fvd descendingSet() {
        fvd fvdVar = this.w;
        if (fvdVar == null) {
            ixd ixdVar = (ixd) this;
            Comparator reverseOrder = Collections.reverseOrder(ixdVar.s);
            fvdVar = ixdVar.isEmpty() ? E(reverseOrder) : new ixd(ixdVar.x.y(), reverseOrder);
            this.w = fvdVar;
            fvdVar.w = this;
        }
        return fvdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final ixd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            zf8.d();
            return null;
        }
        ixd ixdVar = (ixd) this;
        ixd H = ixdVar.H(ixdVar.G(obj, z), ixdVar.x.size());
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
        ixd ixdVar = (ixd) this;
        return ixdVar.H(0, ixdVar.F(obj, false));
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
        ixd ixdVar = (ixd) this;
        return ixdVar.H(ixdVar.G(obj, true), ixdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ixd ixdVar = (ixd) this;
        return ixdVar.H(0, ixdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ixd ixdVar = (ixd) this;
        return ixdVar.H(ixdVar.G(obj, z), ixdVar.x.size());
    }
}
