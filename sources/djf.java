// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class djf extends c7f implements sjf, RandomAccess {
    public final ArrayList b;

    static {
        new djf(10).a = false;
    }

    public djf(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // c7f, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof sjf) {
            collection = ((sjf) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // c7f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // sjf
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // sjf
    public final void f(gbf gbfVar) {
        c();
        this.b.add(gbfVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof gbf)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, ugf.a);
            if (etf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        gbf gbfVar = (gbf) obj;
        String str2 = gbfVar.g() == 0 ? "" : new String(gbfVar.b, gbfVar.m(), gbfVar.g(), ugf.a);
        int m = gbfVar.m();
        if (etf.a.c(m, gbfVar.g() + m, gbfVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // c7f, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof gbf)) {
            return new String((byte[]) remove, ugf.a);
        }
        gbf gbfVar = (gbf) remove;
        return gbfVar.g() == 0 ? "" : new String(gbfVar.b, gbfVar.m(), gbfVar.g(), ugf.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof gbf)) {
            return new String((byte[]) obj2, ugf.a);
        }
        gbf gbfVar = (gbf) obj2;
        return gbfVar.g() == 0 ? "" : new String(gbfVar.b, gbfVar.m(), gbfVar.g(), ugf.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // yhf
    public final yhf zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            qf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new djf(arrayList2);
    }

    @Override // sjf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // sjf
    public final sjf zze() {
        return this.a ? new hsf(this) : this;
    }

    public djf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // c7f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
