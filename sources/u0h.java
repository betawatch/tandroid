// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u0h extends tog implements j1h, RandomAccess {
    public final ArrayList b;

    static {
        new u0h(10).a = false;
    }

    public u0h(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // tog, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof j1h) {
            collection = ((j1h) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // tog, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // j1h
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // j1h
    public final void f(xsg xsgVar) {
        c();
        this.b.add(xsgVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof xsg)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, lyg.a);
            if (vah.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        xsg xsgVar = (xsg) obj;
        String str2 = xsgVar.g() == 0 ? "" : new String(xsgVar.b, xsgVar.m(), xsgVar.g(), lyg.a);
        int m = xsgVar.m();
        if (vah.a.c(m, xsgVar.g() + m, xsgVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // tog, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof xsg)) {
            return new String((byte[]) remove, lyg.a);
        }
        xsg xsgVar = (xsg) remove;
        return xsgVar.g() == 0 ? "" : new String(xsgVar.b, xsgVar.m(), xsgVar.g(), lyg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof xsg)) {
            return new String((byte[]) obj2, lyg.a);
        }
        xsg xsgVar = (xsg) obj2;
        return xsgVar.g() == 0 ? "" : new String(xsgVar.b, xsgVar.m(), xsgVar.g(), lyg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // pzg
    public final pzg zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            le8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new u0h(arrayList2);
    }

    @Override // j1h
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // j1h
    public final j1h zze() {
        return this.a ? new y9h(this) : this;
    }

    public u0h(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // tog, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
