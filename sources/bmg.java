// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class bmg extends skg implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient bmg w;

    public bmg(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static fog E(Comparator comparator) {
        if (ing.b == comparator) {
            return fog.y;
        }
        jig jigVar = dkg.n;
        return new fog(ung.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final bmg descendingSet() {
        bmg bmgVar = this.w;
        if (bmgVar == null) {
            fog fogVar = (fog) this;
            Comparator reverseOrder = Collections.reverseOrder(fogVar.s);
            bmgVar = fogVar.isEmpty() ? E(reverseOrder) : new fog(fogVar.x.y(), reverseOrder);
            this.w = bmgVar;
            bmgVar.w = this;
        }
        return bmgVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final fog subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            q78.d();
            return null;
        }
        fog fogVar = (fog) this;
        fog H = fogVar.H(fogVar.G(obj, z), fogVar.x.size());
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
        fog fogVar = (fog) this;
        return fogVar.H(0, fogVar.F(obj, false));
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
        fog fogVar = (fog) this;
        return fogVar.H(fogVar.G(obj, true), fogVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        fog fogVar = (fog) this;
        return fogVar.H(0, fogVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        fog fogVar = (fog) this;
        return fogVar.H(fogVar.G(obj, z), fogVar.x.size());
    }
}
