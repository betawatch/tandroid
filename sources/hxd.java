// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hxd extends evd {
    public static final hxd y;
    public final transient gtd x;

    static {
        mrd mrdVar = gtd.n;
        y = new hxd(xwd.w, lwd.b);
    }

    public hxd(gtd gtdVar, Comparator comparator) {
        super(comparator);
        this.x = gtdVar;
    }

    @Override // vtd
    public final gtd A() {
        return this.x;
    }

    public final int F(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.x, obj, this.s);
        return binarySearch >= 0 ? z ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    public final int G(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.x, obj, this.s);
        return binarySearch >= 0 ? z ? binarySearch : binarySearch + 1 : ~binarySearch;
    }

    public final hxd H(int i, int i2) {
        gtd gtdVar = this.x;
        if (i == 0) {
            if (i2 == gtdVar.size()) {
                return this;
            }
            i = 0;
        }
        Comparator comparator = this.s;
        return i < i2 ? new hxd(gtdVar.subList(i, i2), comparator) : evd.E(comparator);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int G = G(obj, true);
        gtd gtdVar = this.x;
        if (G == gtdVar.size()) {
            return null;
        }
        return gtdVar.get(G);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.x, obj, this.s) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof kwd) {
            collection = ((kwd) collection).zza();
        }
        Comparator comparator = this.s;
        if (!tcf.a(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        mrd listIterator = this.x.listIterator(0);
        Iterator it = collection.iterator();
        if (listIterator.hasNext()) {
            Object next = it.next();
            Object next2 = listIterator.next();
            while (true) {
                try {
                    int compare = comparator.compare(next2, next);
                    if (compare >= 0) {
                        if (compare != 0) {
                            break;
                        }
                        if (!it.hasNext()) {
                            return true;
                        }
                        next = it.next();
                    } else {
                        if (!listIterator.hasNext()) {
                            break;
                        }
                        next2 = listIterator.next();
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.x.y().listIterator(0);
    }

    @Override // vtd, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            gtd gtdVar = this.x;
            if (gtdVar.size() == set.size()) {
                if (isEmpty()) {
                    return true;
                }
                Comparator comparator = this.s;
                if (!tcf.a(comparator, set)) {
                    return containsAll(set);
                }
                Iterator it = set.iterator();
                try {
                    mrd listIterator = gtdVar.listIterator(0);
                    while (listIterator.hasNext()) {
                        Object next = listIterator.next();
                        Object next2 = it.next();
                        if (next2 != null && comparator.compare(next, next2) == 0) {
                        }
                    }
                    return true;
                } catch (ClassCastException | NoSuchElementException unused) {
                }
            }
        }
        return false;
    }

    @Override // evd, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.x.get(0);
        }
        w95.o();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int F = F(obj, true) - 1;
        if (F == -1) {
            return null;
        }
        return this.x.get(F);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int G = G(obj, false);
        gtd gtdVar = this.x;
        if (G == gtdVar.size()) {
            return null;
        }
        return gtdVar.get(G);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.x.listIterator(0);
    }

    @Override // evd, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            w95.o();
            return null;
        }
        return this.x.get(r1.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int F = F(obj, false) - 1;
        if (F == -1) {
            return null;
        }
        return this.x.get(F);
    }

    @Override // sad
    public final int p(Object[] objArr) {
        return this.x.p(objArr);
    }

    @Override // sad
    public final int q() {
        return this.x.q();
    }

    @Override // sad
    public final int s() {
        return this.x.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x.size();
    }

    @Override // sad
    public final vfc u() {
        return this.x.listIterator(0);
    }

    @Override // sad
    public final Object[] v() {
        return this.x.v();
    }
}
