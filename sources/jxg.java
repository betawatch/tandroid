// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jxg extends bwg implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient jxg w;

    public jxg(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static nzg E(Comparator comparator) {
        if (qyg.b == comparator) {
            return nzg.y;
        }
        stg stgVar = mvg.n;
        return new nzg(czg.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final jxg descendingSet() {
        jxg jxgVar = this.w;
        if (jxgVar == null) {
            nzg nzgVar = (nzg) this;
            Comparator reverseOrder = Collections.reverseOrder(nzgVar.s);
            jxgVar = nzgVar.isEmpty() ? E(reverseOrder) : new nzg(nzgVar.x.y(), reverseOrder);
            this.w = jxgVar;
            jxgVar.w = this;
        }
        return jxgVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final nzg subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            h58.d();
            return null;
        }
        nzg nzgVar = (nzg) this;
        nzg H = nzgVar.H(nzgVar.G(obj, z), nzgVar.x.size());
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
        nzg nzgVar = (nzg) this;
        return nzgVar.H(0, nzgVar.F(obj, false));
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
        nzg nzgVar = (nzg) this;
        return nzgVar.H(nzgVar.G(obj, true), nzgVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        nzg nzgVar = (nzg) this;
        return nzgVar.H(0, nzgVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        nzg nzgVar = (nzg) this;
        return nzgVar.H(nzgVar.G(obj, z), nzgVar.x.size());
    }
}
