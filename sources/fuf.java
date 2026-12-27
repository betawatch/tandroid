// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fuf extends wsf implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient fuf w;

    public fuf(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static jwf E(Comparator comparator) {
        if (mvf.b == comparator) {
            return jwf.y;
        }
        mqf mqfVar = gsf.n;
        return new jwf(yvf.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final fuf descendingSet() {
        fuf fufVar = this.w;
        if (fufVar == null) {
            jwf jwfVar = (jwf) this;
            Comparator reverseOrder = Collections.reverseOrder(jwfVar.s);
            fufVar = jwfVar.isEmpty() ? E(reverseOrder) : new jwf(jwfVar.x.y(), reverseOrder);
            this.w = fufVar;
            fufVar.w = this;
        }
        return fufVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final jwf subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            le8.d();
            return null;
        }
        jwf jwfVar = (jwf) this;
        jwf H = jwfVar.H(jwfVar.G(obj, z), jwfVar.x.size());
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
        jwf jwfVar = (jwf) this;
        return jwfVar.H(0, jwfVar.F(obj, false));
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
        jwf jwfVar = (jwf) this;
        return jwfVar.H(jwfVar.G(obj, true), jwfVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        jwf jwfVar = (jwf) this;
        return jwfVar.H(0, jwfVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        jwf jwfVar = (jwf) this;
        return jwfVar.H(jwfVar.G(obj, z), jwfVar.x.size());
    }
}
