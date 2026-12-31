// default package

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sea extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs5 b;
    public final /* synthetic */ hs5 c;

    public /* synthetic */ sea(hs5 hs5Var, hs5 hs5Var2, byte b) {
        this.a = b;
        this.b = hs5Var;
        this.c = hs5Var2;
    }

    public static int k(Set set) {
        return set instanceof sea ? ((sea) set).h() : set.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final hs5 c() {
        int k = k(this.b);
        if (k == 0) {
            return de9.s;
        }
        knh.b(k, "expectedSize");
        gs5 gs5Var = new gs5(k);
        gs5Var.d = new Object[hs5.o(k)];
        vgf g = g();
        while (true) {
            ey5 ey5Var = (ey5) g;
            if (!ey5Var.hasNext()) {
                return gs5Var.h();
            }
            Object next = ey5Var.next();
            next.getClass();
            gs5Var.f(next);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        hs5 hs5Var = this.c;
        hs5 hs5Var2 = this.b;
        switch (b) {
            case 0:
                if (hs5Var2.contains(obj) && hs5Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (hs5Var2.contains(obj) && !((vpa) hs5Var).d.equals(obj)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                return this.b.containsAll(collection) && this.c.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Set set;
        int k;
        if (obj != this) {
            if ((obj instanceof Set) && l() <= (k = k((set = (Set) obj)))) {
                int l = set instanceof sea ? ((sea) set).l() : set.size();
                if (h() >= l) {
                    vgf g = g();
                    int i = 0;
                    while (true) {
                        ey5 ey5Var = (ey5) g;
                        if (ey5Var.hasNext()) {
                            try {
                                if (!set.contains(ey5Var.next())) {
                                    break;
                                }
                                i++;
                            } catch (ClassCastException | NullPointerException unused) {
                            }
                        } else if (i != k) {
                            if (i >= l) {
                                Iterator it = set.iterator();
                                int i2 = 0;
                                while (it.hasNext()) {
                                    it.next();
                                    i2++;
                                    if (i2 > i) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final vgf g() {
        byte b = this.a;
        hs5 hs5Var = this.c;
        hs5 hs5Var2 = this.b;
        switch (b) {
            case 0:
                return new ey5(hs5Var2, hs5Var);
            default:
                return new ey5(hs5Var2, (vpa) hs5Var);
        }
    }

    public final int h() {
        byte b = this.a;
        hs5 hs5Var = this.b;
        switch (b) {
            case 0:
                return Math.min(k(hs5Var), k(this.c));
            default:
                return k(hs5Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.a;
        hs5 hs5Var = this.b;
        hs5 hs5Var2 = this.c;
        switch (b) {
            case 0:
                return Collections.disjoint(hs5Var2, hs5Var);
            default:
                return ((vpa) hs5Var2).containsAll(hs5Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        switch (this.a) {
        }
        return g();
    }

    public final int l() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return Math.max(this.b.size() - k((vpa) this.c), 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.a;
        hs5 hs5Var = this.c;
        hs5 hs5Var2 = this.b;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = hs5Var2.iterator();
                while (it.hasNext()) {
                    if (hs5Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = hs5Var2.iterator();
                while (it2.hasNext()) {
                    if (!((vpa) hs5Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
