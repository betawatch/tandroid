// default package

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gaa extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq5 b;
    public final /* synthetic */ jq5 c;

    public /* synthetic */ gaa(jq5 jq5Var, jq5 jq5Var2, byte b) {
        this.a = b;
        this.b = jq5Var;
        this.c = jq5Var2;
    }

    public static int k(Set set) {
        return set instanceof gaa ? ((gaa) set).h() : set.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final jq5 c() {
        int k = k(this.b);
        if (k == 0) {
            return ka9.s;
        }
        inh.b(k, "expectedSize");
        iq5 iq5Var = new iq5(k);
        iq5Var.d = new Object[jq5.o(k)];
        ugf g = g();
        while (true) {
            bw5 bw5Var = (bw5) g;
            if (!bw5Var.hasNext()) {
                return iq5Var.h();
            }
            Object next = bw5Var.next();
            next.getClass();
            iq5Var.f(next);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        jq5 jq5Var = this.c;
        jq5 jq5Var2 = this.b;
        switch (b) {
            case 0:
                if (jq5Var2.contains(obj) && jq5Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (jq5Var2.contains(obj) && !((yka) jq5Var).d.equals(obj)) {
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
                int l = set instanceof gaa ? ((gaa) set).l() : set.size();
                if (h() >= l) {
                    ugf g = g();
                    int i = 0;
                    while (true) {
                        bw5 bw5Var = (bw5) g;
                        if (bw5Var.hasNext()) {
                            try {
                                if (!set.contains(bw5Var.next())) {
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

    public final ugf g() {
        byte b = this.a;
        jq5 jq5Var = this.c;
        jq5 jq5Var2 = this.b;
        switch (b) {
            case 0:
                return new bw5(jq5Var2, jq5Var);
            default:
                return new bw5(jq5Var2, (yka) jq5Var);
        }
    }

    public final int h() {
        byte b = this.a;
        jq5 jq5Var = this.b;
        switch (b) {
            case 0:
                return Math.min(k(jq5Var), k(this.c));
            default:
                return k(jq5Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.a;
        jq5 jq5Var = this.b;
        jq5 jq5Var2 = this.c;
        switch (b) {
            case 0:
                return Collections.disjoint(jq5Var2, jq5Var);
            default:
                return ((yka) jq5Var2).containsAll(jq5Var);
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
                return Math.max(this.b.size() - k((yka) this.c), 0);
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
        jq5 jq5Var = this.c;
        jq5 jq5Var2 = this.b;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = jq5Var2.iterator();
                while (it.hasNext()) {
                    if (jq5Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = jq5Var2.iterator();
                while (it2.hasNext()) {
                    if (!((yka) jq5Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
