// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class uwd extends lvd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient uwd w;

    public uwd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static xyd E(Comparator comparator) {
        if (byd.b == comparator) {
            return xyd.y;
        }
        ctd ctdVar = wud.n;
        return new xyd(nyd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final uwd descendingSet() {
        uwd uwdVar = this.w;
        if (uwdVar == null) {
            xyd xydVar = (xyd) this;
            Comparator reverseOrder = Collections.reverseOrder(xydVar.s);
            uwdVar = xydVar.isEmpty() ? E(reverseOrder) : new xyd(xydVar.x.y(), reverseOrder);
            this.w = uwdVar;
            uwdVar.w = this;
        }
        return uwdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final xyd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            ab8.i();
            return null;
        }
        xyd xydVar = (xyd) this;
        xyd H = xydVar.H(xydVar.G(obj, z), xydVar.x.size());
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
        xyd xydVar = (xyd) this;
        return xydVar.H(0, xydVar.F(obj, false));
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
        xyd xydVar = (xyd) this;
        return xydVar.H(xydVar.G(obj, true), xydVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        xyd xydVar = (xyd) this;
        return xydVar.H(0, xydVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        xyd xydVar = (xyd) this;
        return xydVar.H(xydVar.G(obj, z), xydVar.x.size());
    }
}
