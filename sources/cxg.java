// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cxg extends uvg implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient cxg w;

    public cxg(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static gzg E(Comparator comparator) {
        if (jyg.b == comparator) {
            return gzg.y;
        }
        ltg ltgVar = fvg.n;
        return new gzg(vyg.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final cxg descendingSet() {
        cxg cxgVar = this.w;
        if (cxgVar == null) {
            gzg gzgVar = (gzg) this;
            Comparator reverseOrder = Collections.reverseOrder(gzgVar.s);
            cxgVar = gzgVar.isEmpty() ? E(reverseOrder) : new gzg(gzgVar.x.y(), reverseOrder);
            this.w = cxgVar;
            cxgVar.w = this;
        }
        return cxgVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final gzg subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            r28.d();
            return null;
        }
        gzg gzgVar = (gzg) this;
        gzg H = gzgVar.H(gzgVar.G(obj, z), gzgVar.x.size());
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
        gzg gzgVar = (gzg) this;
        return gzgVar.H(0, gzgVar.F(obj, false));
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
        gzg gzgVar = (gzg) this;
        return gzgVar.H(gzgVar.G(obj, true), gzgVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        gzg gzgVar = (gzg) this;
        return gzgVar.H(0, gzgVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        gzg gzgVar = (gzg) this;
        return gzgVar.H(gzgVar.G(obj, z), gzgVar.x.size());
    }
}
