// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uhf extends t5f implements jif, RandomAccess {
    public final ArrayList b;

    static {
        new uhf(10).a = false;
    }

    public uhf(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // t5f, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof jif) {
            collection = ((jif) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // t5f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // jif
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // jif
    public final void f(x9f x9fVar) {
        c();
        this.b.add(x9fVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof x9f)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, lff.a);
            if (vrf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        x9f x9fVar = (x9f) obj;
        String str2 = x9fVar.g() == 0 ? "" : new String(x9fVar.b, x9fVar.m(), x9fVar.g(), lff.a);
        int m = x9fVar.m();
        if (vrf.a.c(m, x9fVar.g() + m, x9fVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // t5f, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof x9f)) {
            return new String((byte[]) remove, lff.a);
        }
        x9f x9fVar = (x9f) remove;
        return x9fVar.g() == 0 ? "" : new String(x9fVar.b, x9fVar.m(), x9fVar.g(), lff.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof x9f)) {
            return new String((byte[]) obj2, lff.a);
        }
        x9f x9fVar = (x9f) obj2;
        return x9fVar.g() == 0 ? "" : new String(x9fVar.b, x9fVar.m(), x9fVar.g(), lff.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // pgf
    public final pgf zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            qe8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new uhf(arrayList2);
    }

    @Override // jif
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // jif
    public final jif zze() {
        return this.a ? new yqf(this) : this;
    }

    public uhf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // t5f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
