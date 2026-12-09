// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class sxd extends jwd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient sxd w;

    public sxd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static uzd E(Comparator comparator) {
        if (zyd.b == comparator) {
            return uzd.y;
        }
        ztd ztdVar = tvd.n;
        return new uzd(lzd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final sxd descendingSet() {
        sxd sxdVar = this.w;
        if (sxdVar == null) {
            uzd uzdVar = (uzd) this;
            Comparator reverseOrder = Collections.reverseOrder(uzdVar.s);
            sxdVar = uzdVar.isEmpty() ? E(reverseOrder) : new uzd(uzdVar.x.y(), reverseOrder);
            this.w = sxdVar;
            sxdVar.w = this;
        }
        return sxdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final uzd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            mc8.i();
            return null;
        }
        uzd uzdVar = (uzd) this;
        uzd H = uzdVar.H(uzdVar.G(obj, z), uzdVar.x.size());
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
        uzd uzdVar = (uzd) this;
        return uzdVar.H(0, uzdVar.F(obj, false));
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
        uzd uzdVar = (uzd) this;
        return uzdVar.H(uzdVar.G(obj, true), uzdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        uzd uzdVar = (uzd) this;
        return uzdVar.H(0, uzdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        uzd uzdVar = (uzd) this;
        return uzdVar.H(uzdVar.G(obj, z), uzdVar.x.size());
    }
}
