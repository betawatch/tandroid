// default package

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class n3 extends AbstractCollection implements List {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public Collection c;
    public final Collection d;
    public final AbstractCollection e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Serializable h;

    public n3(blg blgVar, Object obj, List list, n3 n3Var) {
        this.h = blgVar;
        this.f = blgVar;
        this.b = obj;
        this.c = list;
        this.e = n3Var;
        this.d = n3Var == null ? null : n3Var.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                g();
                boolean isEmpty = this.c.isEmpty();
                boolean add = this.c.add(obj);
                if (add) {
                    ((a3) serializable).f++;
                    if (isEmpty) {
                        c();
                    }
                }
                return add;
            case 1:
                zzb();
                boolean isEmpty2 = this.c.isEmpty();
                boolean add2 = this.c.add(obj);
                if (add2) {
                    ((blg) serializable).d++;
                    if (isEmpty2) {
                        k();
                        return true;
                    }
                }
                return add2;
            default:
                zzb();
                boolean isEmpty3 = this.c.isEmpty();
                boolean add3 = this.c.add(obj);
                if (!add3 || !isEmpty3) {
                    return add3;
                }
                k();
                return true;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.a;
        Serializable serializable = this.h;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = ((List) this.c).addAll(i, collection);
                    if (z) {
                        ((a3) serializable).f += this.c.size() - size;
                        if (size == 0) {
                            c();
                        }
                    }
                }
                return z;
            case 1:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean addAll = ((List) this.c).addAll(i, collection);
                if (addAll) {
                    ((blg) serializable).d += this.c.size() - size2;
                    if (size2 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size3 = size();
                boolean addAll2 = ((List) this.c).addAll(i, collection);
                if (addAll2) {
                    this.c.size();
                    if (size3 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll2;
        }
    }

    public final void c() {
        n3 n3Var = (n3) this.e;
        if (n3Var != null) {
            n3Var.c();
        } else {
            ((a3) this.f).e.put(this.b, this.c);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                int size = size();
                if (size != 0) {
                    this.c.clear();
                    ((a3) serializable).f -= size;
                    h();
                    break;
                }
                break;
            case 1:
                int size2 = size();
                if (size2 != 0) {
                    this.c.clear();
                    ((blg) serializable).d -= size2;
                    l();
                    break;
                }
                break;
            default:
                if (size() != 0) {
                    this.c.clear();
                    l();
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (obj != this) {
                    g();
                    break;
                }
                break;
            case 1:
                if (obj != this) {
                    zzb();
                    break;
                }
                break;
            default:
                if (obj != this) {
                    zzb();
                    break;
                }
                break;
        }
        return this.c.equals(obj);
    }

    public final void g() {
        Collection collection;
        n3 n3Var = (n3) this.e;
        if (n3Var != null) {
            n3Var.g();
            if (n3Var.c != this.d) {
                uh.c();
                return;
            }
            return;
        }
        if (!this.c.isEmpty() || (collection = (Collection) ((a3) this.f).e.get(this.b)) == null) {
            return;
        }
        this.c = collection;
    }

    @Override // java.util.List
    public final Object get(int i) {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).get(i);
    }

    public final void h() {
        n3 n3Var = (n3) this.e;
        if (n3Var != null) {
            n3Var.h();
        } else if (this.c.isEmpty()) {
            ((a3) this.f).e.remove(this.b);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                g();
                return new e3(this);
            case 1:
                zzb();
                return new e3(this, (byte) 0);
            default:
                zzb();
                return new e3(this, (char) 0);
        }
    }

    public final void k() {
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                n3 n3Var = (n3) abstractCollection;
                if (n3Var == null) {
                    ((blg) serializable).c.put(obj, this.c);
                    break;
                } else {
                    n3Var.k();
                    break;
                }
            default:
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 == null) {
                    ((avi) serializable).c.put(obj, this.c);
                    break;
                } else {
                    n3Var2.k();
                    break;
                }
        }
    }

    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                n3 n3Var = (n3) abstractCollection;
                if (n3Var == null) {
                    if (this.c.isEmpty()) {
                        ((blg) serializable).c.remove(obj);
                        break;
                    }
                } else {
                    n3Var.l();
                    break;
                }
                break;
            default:
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 == null) {
                    if (this.c.isEmpty()) {
                        ((avi) serializable).c.remove(obj);
                        break;
                    }
                } else {
                    n3Var2.l();
                    break;
                }
                break;
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.a) {
            case 0:
                g();
                return new m3(this);
            case 1:
                zzb();
                return new ckg(this);
            default:
                zzb();
                return new lsi(this);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.a;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                g();
                Object remove = ((List) this.c).remove(i);
                a3 a3Var = (a3) serializable;
                a3Var.f--;
                h();
                return remove;
            case 1:
                zzb();
                Object remove2 = ((List) this.c).remove(i);
                blg blgVar = (blg) serializable;
                blgVar.d--;
                l();
                return remove2;
            default:
                zzb();
                Object remove3 = ((List) this.c).remove(i);
                l();
                return remove3;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        ((a3) serializable).f += this.c.size() - size;
                        h();
                        break;
                    }
                }
                break;
            case 1:
                if (!collection.isEmpty()) {
                    int size2 = size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        ((blg) serializable).d += this.c.size() - size2;
                        l();
                        break;
                    }
                }
                break;
            default:
                if (!collection.isEmpty()) {
                    size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        this.c.size();
                        l();
                        break;
                    }
                }
                break;
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                collection.getClass();
                int size = size();
                boolean retainAll = this.c.retainAll(collection);
                if (retainAll) {
                    ((a3) serializable).f += this.c.size() - size;
                    h();
                }
                return retainAll;
            case 1:
                collection.getClass();
                int size2 = size();
                boolean retainAll2 = this.c.retainAll(collection);
                if (retainAll2) {
                    ((blg) serializable).d += this.c.size() - size2;
                    l();
                }
                return retainAll2;
            default:
                collection.getClass();
                size();
                boolean retainAll3 = this.c.retainAll(collection);
                if (retainAll3) {
                    this.c.size();
                    l();
                }
                return retainAll3;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return ((List) this.c).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        byte b = this.a;
        Serializable serializable = this.h;
        Object obj = this.b;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 0:
                g();
                a3 a3Var = (a3) serializable;
                List subList = ((List) this.c).subList(i, i2);
                n3 n3Var = (n3) abstractCollection;
                if (n3Var != null) {
                    this = n3Var;
                }
                return subList instanceof RandomAccess ? new j3(a3Var, obj, subList, this) : new n3(a3Var, obj, subList, this);
            case 1:
                zzb();
                blg blgVar = (blg) serializable;
                List subList2 = ((List) this.c).subList(i, i2);
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 != null) {
                    this = n3Var2;
                }
                return subList2 instanceof RandomAccess ? new fjg(blgVar, obj, subList2, this) : new n3(blgVar, obj, subList2, this);
            default:
                zzb();
                List subList3 = ((List) this.c).subList(i, i2);
                n3 n3Var3 = (n3) abstractCollection;
                if (n3Var3 != null) {
                    this = n3Var3;
                }
                avi aviVar = (avi) serializable;
                return subList3 instanceof RandomAccess ? new foi(aviVar, obj, subList3, this) : new n3(aviVar, obj, subList3, this);
        }
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        switch (this.a) {
            case 0:
                g();
                break;
            case 1:
                zzb();
                break;
            default:
                zzb();
                break;
        }
        return this.c.toString();
    }

    public final void zzb() {
        Collection collection;
        Collection collection2;
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        Collection collection3 = this.d;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                n3 n3Var = (n3) abstractCollection;
                if (n3Var == null) {
                    if (this.c.isEmpty() && (collection = (Collection) ((blg) serializable).c.get(obj)) != null) {
                        this.c = collection;
                        break;
                    }
                } else {
                    n3Var.zzb();
                    if (n3Var.c != collection3) {
                        uh.c();
                        break;
                    }
                }
                break;
            default:
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 == null) {
                    if (this.c.isEmpty() && (collection2 = (Collection) ((avi) serializable).c.get(obj)) != null) {
                        this.c = collection2;
                        break;
                    }
                } else {
                    n3Var2.zzb();
                    if (n3Var2.c != collection3) {
                        uh.c();
                        break;
                    }
                }
                break;
        }
    }

    public n3(avi aviVar, Object obj, List list, n3 n3Var) {
        this.h = aviVar;
        this.f = aviVar;
        this.b = obj;
        this.c = list;
        this.e = n3Var;
        this.d = n3Var == null ? null : n3Var.c;
    }

    public n3(a3 a3Var, Object obj, List list, n3 n3Var) {
        this.h = a3Var;
        this.f = a3Var;
        this.b = obj;
        this.c = list;
        this.e = n3Var;
        this.d = n3Var == null ? null : n3Var.c;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.a) {
            case 0:
                g();
                return new m3(this, i);
            case 1:
                zzb();
                return new ckg(this, i);
            default:
                zzb();
                return new lsi(this, i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                g();
                boolean remove = this.c.remove(obj);
                if (remove) {
                    a3 a3Var = (a3) serializable;
                    a3Var.f--;
                    h();
                }
                return remove;
            case 1:
                zzb();
                boolean remove2 = this.c.remove(obj);
                if (remove2) {
                    blg blgVar = (blg) serializable;
                    blgVar.d--;
                    l();
                }
                return remove2;
            default:
                zzb();
                boolean remove3 = this.c.remove(obj);
                if (remove3) {
                    l();
                }
                return remove3;
        }
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.a;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                g();
                boolean isEmpty = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                ((a3) serializable).f++;
                if (isEmpty) {
                    c();
                    break;
                }
                break;
            case 1:
                zzb();
                boolean isEmpty2 = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                ((blg) serializable).d++;
                if (isEmpty2) {
                    k();
                    break;
                }
                break;
            default:
                zzb();
                boolean isEmpty3 = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                if (isEmpty3) {
                    k();
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = this.c.addAll(collection);
                    if (z) {
                        ((a3) serializable).f += this.c.size() - size;
                        if (size == 0) {
                            c();
                        }
                    }
                }
                return z;
            case 1:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean addAll = this.c.addAll(collection);
                if (addAll) {
                    ((blg) serializable).d += this.c.size() - size2;
                    if (size2 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size3 = size();
                boolean addAll2 = this.c.addAll(collection);
                if (addAll2) {
                    this.c.size();
                    if (size3 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll2;
        }
    }
}
