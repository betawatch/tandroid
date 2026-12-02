// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class gud extends xsd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient gud w;

    public gud(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static iwd E(Comparator comparator) {
        if (nvd.b == comparator) {
            return iwd.y;
        }
        nqd nqdVar = hsd.n;
        return new iwd(zvd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final gud descendingSet() {
        gud gudVar = this.w;
        if (gudVar == null) {
            iwd iwdVar = (iwd) this;
            Comparator reverseOrder = Collections.reverseOrder(iwdVar.s);
            gudVar = iwdVar.isEmpty() ? E(reverseOrder) : new iwd(iwdVar.x.y(), reverseOrder);
            this.w = gudVar;
            gudVar.w = this;
        }
        return gudVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final iwd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            af8.d();
            return null;
        }
        iwd iwdVar = (iwd) this;
        iwd H = iwdVar.H(iwdVar.G(obj, z), iwdVar.x.size());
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
        iwd iwdVar = (iwd) this;
        return iwdVar.H(0, iwdVar.F(obj, false));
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
        iwd iwdVar = (iwd) this;
        return iwdVar.H(iwdVar.G(obj, true), iwdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        iwd iwdVar = (iwd) this;
        return iwdVar.H(0, iwdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        iwd iwdVar = (iwd) this;
        return iwdVar.H(iwdVar.G(obj, z), iwdVar.x.size());
    }
}
